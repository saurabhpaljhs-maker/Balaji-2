/**
 * Enhanced Java application for DevOps demo
 * Features: Logging, env config, basic validation
 */
public class App {

    public static void main(String[] args) {
        System.out.println("🚀 Application started...");

        App app = new App();

        // Input simulation
        int a = 10;
        int b = 20;

        int result = app.add(a, b);
        System.out.println("Sum: " + result);

        // Environment check
        String env = app.getEnvironment();
        System.out.println("Running in environment: " + env);

        // Health check simulation
        app.healthCheck();

        // Deployment simulation
        app.deployStatus(true);
    }

    // Addition logic
    public int add(int a, int b) {
        return a + b;
    }

    // Environment variable (used in real DevOps)
    public String getEnvironment() {
        return System.getenv().getOrDefault("APP_ENV", "DEV");
    }

    // Basic health check (used in monitoring)
    public void healthCheck() {
        System.out.println("🔍 Performing health check...");
        System.out.println("✅ Application is healthy");
    }

    // Deployment status
    public void deployStatus(boolean status) {
        if (status) {
            System.out.println("✅ Deployment successful");
        } else {
            System.out.println("❌ Deployment failed");
        }
    }
}
