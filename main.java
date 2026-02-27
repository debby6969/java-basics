public class Main{
  public static void main(String[] args) {
    String random ; // a variable doesn't need to have a value it can be declared later or it doen't need to be declared
    String name = "DEBARUN"; // assigns variable called name to the string "DEBARUN"
    System.out.println(name); // prints name
    System.out.println("Hello World"); // prints Hello World
    int myNum = 14; // assigns variable called myNum to the integer 14
    System.out.println(myNum); // prints myNum
    System.out.println("Hello " + name); // prints Hello DEBARUN
    String lastName = "Ghosh"; // assigns variable called lastName to the string "Ghosh"
    String fullName = name + " " + lastName; // assigns variable called fullName to the string "DEBARUN Ghosh"
    System.out.println(fullName); //prints fullName
    int x = 1000, y = 250, z = 500;//assigns multiple variables on 1 line
    System.out.println(x + y + z); //prints the variabes added together
    int a, b, c; //declares 3 integer variables
    a = b = c = 50; //makes all of the variables equal to 50
    System.out.println(c + b + a);//prints the variables added together
    /*All Java variables must be identified with unique names.

These unique names are called identifiers.

Identifiers can be short names (like x and y) or more descriptive names (age, sum, totalVolume).

Note: It is recommended to use descriptive names in order to create understandable and maintainable code
    */
    char myLetter = 'D';         // Character assigns variable called myLetter to the character 'D'
    boolean myBool = true;       // Boolean assigns variable called myBool to the boolean true
    float myFloatNum = 5.69f;    // Floating point number assigns variable called myFloatNum to the floating point number 5.69f
    byte myByte = 100;          // 1 byte	Stores whole numbers from -128 to 127
    int myInt = 14; 
    double myDouble = myInt; // Automatic casting: int to double.THIS IS AUTOMATIC CASTING.THIS IS WAIDENING CASTING AS WELL IT MAKES IT A DOUBLE TO SEE DECIMALS.

    System.out.println(myInt);      // Outputs 14
    System.out.println(myDouble);   // Outputs 14.0
    double Double = 9.78d;
    int theInt = (int) Double; // Explicit casting: double to int.THIS IS NARROWING CASTING.THIS TYPE OF CASTING MAKES IT A INTEGER TO REMOVE DECIMALS.THIS IS ALSO MANUAL CASTING.

    System.out.println(Double); // Outputs 9.78
    System.out.println(theInt);//no decimal 
    String txt = "Hello World";
    System.out.println(txt.toUpperCase());   // Outputs "HELLO WORLD"
    System.out.println(txt.toLowerCase());   // Outputs "hello world"
    String e = "09";
    int f = 20;
    String v = f + e;  
    System.out.println(v);
    int i = 0;
    while (i < 5) {
      System.out.println(i);
      i++; /*remove this line to make the loop infinite*/
    }
    System.out.println(txt.length());//prints the length of the string "Hello World"
    System.out.println(txt.indexOf("W"));//prints the index of the first occurrence of "o" in "Hello World"
    System.out.println("The length of the txt string is: " + txt.length());
    Math.sqrt(64);//square root of 64
    
    }
    
  }
