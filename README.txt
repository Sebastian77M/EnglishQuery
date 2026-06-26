EnglishQuery Translate
---------------------
About:
EnglishQuery is a controlled-English source-to-source translator. It accepts simple English-like query commands and 
translates them into equivalent SQL queries. The project system uses lexical analysis, parsing, abstract syntax tree (AST)
construction, and semantic analysis before generating SQL output. Besides that, it supports higher-level semantics used in
everyday life such as "younger", "top", and "honnor roll" to better differentiate the SQL-like structure of the output and
resolve the meaning of the input sentences before translation.

In addition, it includes the following features:
* controlled English-like query input
* ANTLR-based lexer and parser
* AST construction using a visitor
* semantic resolution of concepts and qualifiers
* SQL generation from resolved user intent

Semantic Processing od the results include these traits:
* table existence checking
* field existence checking
* numeric comparison validation
* concept-to-schema resolution
* qualifier resolution
* aggregate field validation

Dependencies:
* Java JDK 17 or later
* ANTLR 4 complete jar

Structure of the project:
EngliishQuery
   ‒grammar
      EnglishQuery.g4
   ‒src/
      ast/
         IntentQueryNode.java
         IntentType.java
         ModifierNode.java
         ResolvedQueryNode.java
         SortDirection.java
      semantic/
         DataType.java
         IntentResolver.java
         Schema.java
         SemanticException.java
         TableInfo.java
      translator/
         SQLTranslator.java
      Main.java
      visitor/
         ASTBuilder.java
   ‒samples/
      <filename>.eq

Installation:
1. Download or extract the project folder.
2. Make sure the ANTLR jar file is available one directory above the project
   folder, named:
   antlr-4.13.1-complete.jar

Option 1 Linux/macOS:
   Build:
      1. Generate lexer/parser:
      java -jar ../antlr-4.13.1-complete.jar -visitor -o generated grammar/EnglishQuery.g4

      2. Compile:
      javac -d . -cp ".:../antlr-4.13.1-complete.jar:src" generated/grammar/*.java src/ast/*.java src/visitor/*.java src/semantic/*.java src/translator/*.java src/Main.java

   Run:
      java -cp ".:../antlr-4.13.1-complete.jar" Main samples/<filename>.eq


Option 2 Windows:
   Build:
      1. Generate lexer/parser:
      java -jar ..\antlr-4.13.1-complete.jar -visitor -o generated grammar\EnglishQuery.g4

      2. Compile:
      javac -d . -cp ".;..\antlr-4.13.1-complete.jar;src" generated\grammar\*.java src\ast\*.java src\visitor\*.java src\semantic\*.java src\translator\*.java src\Main.java

   Run:
      java -cp ".;..\antlr-4.13.1-complete.jar" Main samples\example1.eq

Optional VS Code Setup:
   If using VS Code with the Java extension, the project may require a
   .vscode/settings.json file so that VS Code recognizes the source folders 
   and the ANTLR jar. 
   Example:
   
{
  "java.project.referencedLibraries": [
    "../antlr-4.13.1-complete.jar"
  ],
  "java.project.sourcePaths": [
    "src",
    "generated"
  ]
}

Sample file Inputs:
* list the students who are young
* count the students majoring in computer science
* average gpa for the students in cs
* list the students whose gpa is above 3.5
* list name, gpa of the students who are on honor roll
* count the students who are young and not failing
* lowest students

Error sample files:
* list the students who are young
* count the students majoring in computer science
* list salary of the students who are young
* list the students whose title is above 3

Example of Input:
   *average gpa for the students in cs

   *average name for the students

Example of Output:
   *Parsing successful.
    AST constructed successfully.
    Semantic resolution successful.
    Generated SQL:
    SELECT AVG(gpa) FROM students WHERE major = 'CS';

   *Parsing successful.
    AST constructed successfully.
    Semantic error: concept 'cs' is not valid for table 'courses'.

Notes:
* The generated ANTLR files are created during the build process and are not
  included as handwritten source files.
* This project uses a controlled English-like syntax, not unrestricted natural
  language.