
REM Compile all Java files
powershell -Command "javac -d out (Get-ChildItem -Recurse -Filter *.java src | %% { $_.FullName })"

java -cp out Main