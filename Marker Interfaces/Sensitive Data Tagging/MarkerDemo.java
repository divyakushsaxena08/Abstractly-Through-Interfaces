public class MarkerDemo {
    public static void main(String[] args) {

        UserPassword pwd = new UserPassword("mySecret123");
        UserName name = new UserName("Divya");

        DataProcessor.processData(pwd);
        DataProcessor.processData(name);
    }
}