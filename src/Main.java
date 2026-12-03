public class Main {
    private String unusedToken = "not used anywhere";

    public static void main(String[] args) {
        String[] environments = {"staging", "production"};
        System.out.println(environments.toString());

        String environment = " production ";
        environment.trim();
        System.out.println(environment);

        String greeting = new String("Hello, Java 25!");
        System.out.println(greeting);

        try {
            Integer.parseInt("not-a-number");
        } catch (NumberFormatException exception) {
        }
    }

    private static void unusedHelper() {
        System.out.println("This method is never called");
    }
}
