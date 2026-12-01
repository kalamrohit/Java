// .java is extension for java langauge
// save files in .java file name should be start from capital letter it just best practice




// class keyword is used to create class, class name should also in capital letter
// class name and file name should be same

class First {       

// void main(String args[]) method is entry point which returns nothing and accepts array of strings
// Now static key word is used to call main method without object which is called as implicit call to main by JVM
// public allow to access by JVM
// JVM will find exact same signature are as follow
// in String args[]   arugument name can be diff eg. main(String  a[])   valid 


    public static void main(String args[]){


        // Below statement is used for print output
        // System is built-in Java class from the java.lang package that gives access to system resources like input and output.
        // .out is belongs to System class represent output stream
        //A method of out that prints the text and then moves the cursor to a new line. ln stands for new line
        // ()  holds what you want to pring 
        // "Hello bhai kaise hai" A String, meaning text written inside double quotes. It gets printed exactly as written.
        System.out.println("Hello bhai kaise hai");

    }
}




// how to compile and run 
//  open command promt / terminal
// then javac Filename.java                It will create an .class file which will be executed by jvm
// then java filename 


// user@ubuntu:~/Desktop/java-for-students/01-Basic$ java First
// Hello bhai kaise hai



/// If you get error wile compiling and running


// user@ubuntu:~/Desktop/java-for-students$ javac First.java
// error: file not found: First.java
// Usage: javac <options> <source files>
// use --help for a list of possible options


// the terminal should be opened at 
// user@ubuntu:~/Desktop/java-for-students/01-Basic$    this location

