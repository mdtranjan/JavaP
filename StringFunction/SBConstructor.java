package StringFunction;

public class SBConstructor {
	public static void main(String[] args) {
        // StringBuffer Constructors
        System.out.println("StringBuffer Constructors:");
        
        StringBuffer sb1 = new StringBuffer(); // Default constructor
        System.out.println("sb1 (Welcome:) " + sb1);
        
        StringBuffer sb2 = new StringBuffer("Hello"); // Constructor with string argument
        System.out.println("sb2 (with string): " + sb2);
        
        StringBuffer sb3 = new StringBuffer(50); // Constructor with capacity argument
        System.out.println("sb3 (with capacity): " + sb3.capacity());
        

        // StringBuilder Constructors
        System.out.println("\nStringBuilder Constructors:");
        
        StringBuilder sb4 = new StringBuilder(); // Default constructor
        System.out.println("sb4 (default): " + sb4);
        
        StringBuilder sb5 = new StringBuilder("World"); // Constructor with string argument
        System.out.println("sb5 (with string): " + sb5);
        
        StringBuilder sb6 = new StringBuilder(100); // Constructor with capacity argument
        System.out.println("sb6 (with capacity 100): " + sb6.capacity());
	}
}
