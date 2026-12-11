

public class App {
    public static void main(String[] args) throws Exception {
        String statement = "Hello, World!";
        System.out.println(statement);
        int strCount = statement.length();
        System.out.println(strCount);

        // TestClass functionality
        String testArg = "Test";
        int testId = 2;
        TestClass test = new TestClass(testArg, testId);
        
        System.out.println(test.getId());

        test.SetId(23);

        System.out.println("After SetId use:");
        System.out.println(test.getId());

        System.out.println("After delName use:");
        test.delName();
        System.out.println(test.classAttr);
        
    }
}
