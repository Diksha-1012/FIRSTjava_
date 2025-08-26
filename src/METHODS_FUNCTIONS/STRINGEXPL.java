package METHODS_FUNCTIONS;

public class STRINGEXPL {
    public static void main (String[] args){
//        String message = greet();
//        System.out.println(message);
        String personalised= greetString("prashant");
        System.out.println(personalised);
    }

    static String greetString(String s) {
        String output= "hello " + s ;
        return output;



    }

    static String greet(){
        String greeting = "how are you ";
        return greeting ;
    }
}
