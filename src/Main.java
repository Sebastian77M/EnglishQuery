import ast.IntentQueryNode;
import ast.ResolvedQueryNode;
import generated.EnglishQueryLexer;
import generated.EnglishQueryParser;
import org.antlr.v4.runtime.BaseErrorListener;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.RecognitionException;
import org.antlr.v4.runtime.Recognizer;
import org.antlr.v4.runtime.tree.ParseTree;
import semantic.IntentResolver;
import semantic.Schema;
import semantic.SemanticException;
import translator.SQLTranslator;
import visitor.ASTBuilder;

public class Main {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.err.println("Usage: java Main <input-file>");
            System.exit(1);
        }

        try {
            CharStream input = CharStreams.fromFileName(args[0]);
            EnglishQueryLexer lexer = new EnglishQueryLexer(input);
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            EnglishQueryParser parser = new EnglishQueryParser(tokens);

            parser.removeErrorListeners();
            parser.addErrorListener(new BaseErrorListener() {
                @Override
                public void syntaxError(
                        Recognizer<?, ?> recognizer,
                        Object offendingSymbol,
                        int line,
                        int charPositionInLine,
                        String msg,
                        RecognitionException e
                ) {
                    throw new RuntimeException(
                            "Syntax error at line " + line + ":" + charPositionInLine + " - " + msg
                    );
                }
            });

            ParseTree tree = parser.query();
            System.out.println("Parsing successful.");

            ASTBuilder builder = new ASTBuilder();
            IntentQueryNode ast = (IntentQueryNode) builder.visit(tree);
            System.out.println("AST constructed successfully.");

            Schema schema = new Schema();
            IntentResolver resolver = new IntentResolver(schema);
            ResolvedQueryNode resolved = resolver.resolve(ast);
            System.out.println("Semantic resolution successful.");

            SQLTranslator translator = new SQLTranslator();
            String sql = translator.translate(resolved);

            System.out.println("Generated SQL:");
            System.out.println(sql);

        } catch (SemanticException e) {
            System.err.println(e.getMessage());
            System.exit(1);
        } catch (RuntimeException e) {
            System.err.println(e.getMessage());
            System.exit(1);
        } catch (Exception e) {
            System.err.println("Unexpected error: " + e.getMessage());
            System.exit(1);
        }
    }
}