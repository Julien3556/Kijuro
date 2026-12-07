# Description formelle du langage Kijuro


## Axiom : 


Algo -> 'Algo' ID [GlobalDec] (ProcDef | FoncDef)* ProcMain 


## Structure globale : 

GlobalDec -> 'GLOBAL_DECLARATION{' (DecConst | DecVariable)* '}'

DecConst -> 'CONSTANTE' (TypeSimple ID '=' (Nombre | String | BooleenLitteral) | TypeTable ID [ '[' Entier ']' ] '=' TableauLitteral)

DecVariable -> TypeSimple ID ['=' (Nombre | String | BooleenLitteral)] | TypeTable ID [ '[' Entier ']' ] ['=' TableauLitteral]

TableauLitteral -> '[' ']'
                 | '[' Entier (',' Entier)* ']'
                 | '[' Flottant (',' Flottant)* ']'
                 | '[' String (',' String)* ']'
                 | '[' BooleenLitteral (',' BooleenLitteral)* ']' 


ProcMain -> 'PROCEDURE_MAIN()' '{' DeclarationsVariables BlocInst '}'

BlocInst ->  Instruction *

Instruction -> Affectation 
            | Condition 
            | BoucleWhile 
            | BoucleFor
            | AppelProc 
            | Affichage

Affectation -> 'LET' Variable '=' (Expression | TableauLitteral)

Variable -> ID ['['ExpArith']']

Expression -> (ExpArith|ExpBool)

Affichage -> 'print' '(' [String ','] [Expression]')'

## Déclarations Variables : 

DeclarationsVariables -> (TypeVariable ID [ '[' Entier ']' ])*

TypeVariable -> TypeSimple | TypeTable

TypeSimple -> 'INTEGER'| 'FLOAT'| 'STRING'| 'BOOLEAN'

## Type : 

// Char correspond à tous les caractères ASCII
Char -> '0' | ... | '[DEL]'
Lettre -> 'a' | ... | 'z' | 'A' | ... | 'Z'
Chaine -> (Char)+
ID -> Lettre [Chaine]

Nombre -> Entier | Flottant
Chiffre -> '0' | '1' | ... | '9'
Entier -> (Chiffre)+
Flottant -> (Chiffre)+ '.' (Chiffre)+
String -> '"' (Char)+ '"'
BooleenLitteral -> 'True' | 'False' ;

TypeTable -> 'TABLE_INTEGER'| 'TABLE_FLOAT'| 'TABLE_STRING'| 'TABLE_BOOLEAN'

## Procedure et Fonction :

ProcDef -> 'PROCEDURE' ID '(' [ListeParams] ')' '{' DeclarationsVariables BlocInst'}'
                
FoncDef -> 'FUNCTION' TypeSimple ID '(' [ListeParams] ')' '{' DeclarationsVariables BlocInst Retour'}'

Retour -> 'RETURN' Expression

ListeParams  -> Param (',' Param)*
Param        -> TypeVariable ID

AppelProc -> ID '('[ListeArguments]')'

AppelFonc -> ID '('[ListeArguments]')'

ListeArguments -> ID (',' Variable)*


## Condition : 

Condition -> 'IF' '('ExpBool')' 'ISTRUE' '{' BlocInst '}' [ 'ELSE' '{' BlocInst '}']

## Boucles While et For : 


BoucleWhile -> 'WHILE' '(' ExpBool ')' 'DO' '{' BlocInst '}'

BoucleFor -> 'FOR' '(' 'INTEGER' ID ';' 'LET' ID '=' ExpArith 'TO' ExpArith ';' Pas ')' 'DO' '{' BlocInst '}'

Pas -> ('+' | '-') Entier

## Expression Arithmétique :

ExpArith -> ExpArith '+' Terme | ExpArith '-' Terme | Terme 

Terme ->  Terme '*' Unitaire | Terme '/' Unitaire | Unitaire

Unitaire -> '-' Element | Element

Element -> '(' ExpArith ')' | Operande
                
Operande -> Variable | AppelFonc | Nombre | String

## Expression Booléan/Logique : 

ExpBool  -> TermeXor ('OR' TermeXor)*

TermeXor -> TermeB ('XOR' TermeB)*

TermeB   -> UnitB ('AND' UnitB)*

UnitB -> 'NOT(' ElementB ')'| ElementB

ElementB -> BooleenLitteral | '(' ExpBool ')' | ExpBool | Variable | AppelFonc | Comparaison

Comparaison -> ExpArith OpérateurDeComparaison ExpArith | ExpBool OpérateurDeComparaison ExpBool

OpérateurDeComparaison -> '='| '>'| '<'| '>='| '<='| '!='
