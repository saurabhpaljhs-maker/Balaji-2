/**
 * Simple Java application for Git repository demo
 * Author: Your Name
 * Description: Basic program with methods to simulate real DevOps usage
 */
public class App {

    public static void main(String[] args) {
        System.out.println("🚀 Application started...");

        App app = new App();

        int sum = app.add(10, 20);
        System.out.println("Sum: " + sum);

        String env = app.getEnvironment();
        System.out.println("Running in environment: " + env);

        app.deployStatus(true);
    }

    // Method to add two numbers
    public int add(int a, int b) {
        return a + b;
    }

    // Simulate environment detection (Dev/Test/Prod)
    public String getEnvironment() {
        return System.getenv().getOrDefault("APP_ENV", "DEV");
    }

    // Simulate deployment status
    public void deployStatus(boolean status) {
        if (status) {
            System.out.println("✅ Deployment successful");
        } else {
            System.out.println("❌ Deployment failed");
        }
    }
}