package sujan;

public class App {
    public static String greet(String name) {
        return "Hello, " + name + "! Built by Jenkins.";
    }

    public static void main(String[] args) {
        System.out.println(greet("World"));
    }
}