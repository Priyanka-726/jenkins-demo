public class Test {
    public static void main(String[] args) {
        if (2 + 2 != 4) {
            throw new RuntimeException("Test Failed");
        }
        System.out.println("Test Passed");
    }
}
