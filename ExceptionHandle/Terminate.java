package ExceptionHandle;

public class Terminate {
    public static void main(String[] args) {
        System.out.println("Program Started");

        // Terminate the program using throw
        throw new RuntimeException("Program Terminated using throw");

        // This line will never be executed
        //System.out.println("This will not execute");
    }


}
