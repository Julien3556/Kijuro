@echo off
del /Q *.class 2>nul

echo === Generation JJTree ===
java -cp javacc.jar org.javacc.jjtree.Main Kijuro.jjt
if errorlevel 1 exit /b 1

echo === Generation JavaCC ===
java -cp javacc.jar org.javacc.parser.Main Kijuro.jj
if errorlevel 1 exit /b 1

echo === Compilation Java ===
javac *.java
if errorlevel 1 exit /b 1

echo === Execution ===
java Kijuro < test.kij