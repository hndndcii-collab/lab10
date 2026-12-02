
public class calculater {

    public static int add(int a, int b) {
        return a + b;
    }
    public class test {

        public static void main(String[] args) {

            if (calculater.add(3, 2) != 4) {
                throw new RuntimeException("Test Failed");
            }

            System.out.println("All tests passed!");
            System.out.println("great job!");
        }
    }

}
