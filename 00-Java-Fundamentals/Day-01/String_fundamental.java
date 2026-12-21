public class String_fundamental {
     public static void main(String[] args){

        String s ="Java";
        String l ="Java is good for dsa";

//  Q1.Create a String named language with value Java. Print its length and first character. HintShow solution

        // String Lang = "JAVA";
        // System.out.println(Lang.charAt(0));
        // System.out.println(Lang.length());

    // Q2.Find the length of a String

        // String name = "JAVA";
        // System.out.println(name.length());
  
    // Q3.Find first and last Occurance of an chartacer
        // String s ="Java";
        // System.out.println(s.indexOf("a"));
        // System.out.println(s.lastIndexOf("a"));
     
    //  Q4. Find first and last character

        // String s = "Java";
        // System.out.println(s.charAt(0));
        // System.out.println(s.charAt(s.length()-1));
    
    // Q5. Convert String to uppercase and lowercase

    // System.out.println(s.toUpperCase());
    // System.out.println(s.toLowerCase());

    // Q6.Compare two Strings

    // String m = "JAVA";
    // System.out.println(s.toLowerCase().equals(m.toLowerCase()));
 
    //Q7.Check whether a String contains a word
    
    // System.out.println(s.toLowerCase().contains("java")); 

    // Q8.Extract part of a String
   
    // System.out.println(l.substring(1,8));
    
    // Q9. Replace characters

    System.out.println(s.replace('a','o'));
    System.out.println(l.replace("Java", "Python"));

    // Q10.Split a String into words

    // System.out.println(l.split()); (not correct array will be used)
}
}
