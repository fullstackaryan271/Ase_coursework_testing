# COMP5911 Coursework

# Dates
- *Issued:* Thur 12-Nov-26
- *Deadline:* Thur 03-Dec-26
- *Feedback:* Tue 05-Jan-27

### JUNit4 compile
To compile the java files type the following:

`javac -cp junit-platform-console-standalone-1.9.3.jar *.java -d target`

The ‘-cp’ flag tells the compiler to look for classes in the jar archive. The ‘-d’ flag tell the compiled to put the class files in the directory target.

To run the game type:

`java --class-path target App`

To run the junit on the class files type the following:

`java -jar .\junit-platform-console-standalone-1.9.3.jar --class-path target --select-class <Your test class name>`

The ‘-jar’ flag tells the interpreter to run the program in the jar archive. The ‘--class-path’ flag tells junit to look in the directory 'target', and '--select-class' tell it which test class to run.
