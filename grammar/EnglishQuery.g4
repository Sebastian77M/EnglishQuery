grammar EnglishQuery;

@header {
package generated;
}

query
    : intent projection? request EOF
    ;

intent
    : LIST determiner?
    | COUNT determiner?
    | AVERAGE field=IDENTIFIER FOR determiner?
    | TOP
    | LOWEST
    ;

projection
    : fieldList OF
    ;

fieldList
    : IDENTIFIER (COMMA IDENTIFIER)*
    ;

request
    : entity postEntityPhrase*
    | prefixDescriptor+ entity postEntityPhrase*
    ;

prefixDescriptor
    : concept
    | qualifier
    ;

postEntityPhrase
    : whoArePhrase
    | thatArePhrase
    | onPhrase
    | inPhrase
    | majoringPhrase
    | withPhrase
    | whosePhrase
    ;

whoArePhrase
    : WHO ARE descriptorSequence
    ;

thatArePhrase
    : THAT ARE descriptorSequence
    ;

onPhrase
    : ON concept
    ;

inPhrase
    : IN qualifier
    ;

majoringPhrase
    : MAJORING IN qualifier
    ;

withPhrase
    : WITH comparisonPhrase
    ;

whosePhrase
    : WHOSE IDENTIFIER beVerb comparator number
    ;

descriptorSequence
    : descriptor (AND descriptor)*
    ;

descriptor
    : concept
    | qualifier
    | negatedConcept
    ;

negatedConcept
    : NOT concept
    ;

concept
    : YOUNG
    | HONOR ROLL
    | FAILING
    | HIGH CREDIT LOAD
    ;

qualifier
    : CS
    | COMPUTER SCIENCE
    ;

comparisonPhrase
    : IDENTIFIER comparator number
    ;

comparator
    : ABOVE
    | BELOW
    | GREATER THAN
    | LESS THAN
    | EQUAL TO
    ;

number
    : INT
    | FLOAT
    ;

beVerb
    : IS
    | ARE
    ;

entity
    : STUDENTS
    | COURSES
    ;

determiner
    : THE
    | ALL
    | ALL THE
    ;

LIST      : 'list';
COUNT     : 'count';
AVERAGE   : 'average';
FOR       : 'for';
TOP       : 'top';
LOWEST    : 'lowest';

THE       : 'the';
ALL       : 'all';
OF        : 'of';

WHO       : 'who';
THAT      : 'that';
WHOSE     : 'whose';
ARE       : 'are';
IS        : 'is';
WITH      : 'with';
IN        : 'in';
ON        : 'on';
MAJORING  : 'majoring';
AND       : 'and';
NOT       : 'not';

YOUNG     : 'young';
HONOR     : 'honor';
ROLL      : 'roll';
FAILING   : 'failing';
HIGH      : 'high';
CREDIT    : 'credit';
LOAD      : 'load';

CS        : 'cs';
COMPUTER  : 'computer';
SCIENCE   : 'science';

ABOVE     : 'above';
BELOW     : 'below';
GREATER   : 'greater';
LESS      : 'less';
EQUAL     : 'equal';
THAN      : 'than';
TO        : 'to';

STUDENTS  : 'students';
COURSES   : 'courses';

COMMA      : ',';
FLOAT      : [0-9]+ '.' [0-9]+;
INT        : [0-9]+;
IDENTIFIER : [a-zA-Z_][a-zA-Z0-9_]*;

WS : [ \t\r\n]+ -> skip;