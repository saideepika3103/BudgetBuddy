import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        UserService userService = new UserService();
        ExpenseService expenseService = new ExpenseService();
        CartService cartService = new CartService();
        AnalysisService analysisService = new AnalysisService();
        SettingsService settingsService = new SettingsService();

        while (true) {
            System.out.println("\n===== BUDGET BUDDY =====");
            System.out.println("Welcome to your personal finance manager!");
            System.out.println("1. Register  (New user)");
            System.out.println("2. Login     (Existing user)");
            System.out.println("3. Exit      (Close application)");
            System.out.print("\nPlease enter your choice (1-3): ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    userService.register();
                    break;

                case 2:
                    User user = userService.login();

                    if (user != null) {
                        while (true) {
                            System.out.println("\n===== MAIN MENU =====");
                            System.out.println("What would you like to do today?");
                            System.out.println("1. Explore Platforms  (Shopping, Food, Ride)");
                            System.out.println("2. Add Fixed Expense  (Rent, Bills, EMI)");
                            System.out.println("3. Add Daily Expense  (Groceries, Snacks)");
                            System.out.println("4. Manage Cart        (View, Remove, Checkout)");
                            System.out.println("5. Expense Summary    (View Total Spendings)");
                            System.out.println("6. Smart Analysis     (Get Financial Insights)");
                            System.out.println("7. Settings           (Update Profile)");
                            System.out.println("8. Logout             (Sign out)");
                            System.out.print("\nPlease select an option (1-8): ");

                            int menuChoice = sc.nextInt();
                            sc.nextLine();

                            switch (menuChoice) {
                                case 1:
                                    cartService.showPlatforms(user);
                                    break;
                                case 2:
                                    expenseService.addFixedExpense(user);
                                    break;
                                case 3:
                                    expenseService.addDailyExpense(user);
                                    break;
                                case 4:
                                    cartService.cartMenu(user);
                                    break;
                                case 5:
                                    expenseService.showSummary(user, cartService);
                                    break;
                                case 6:
                                    analysisService.showAnalysis(user, expenseService, cartService);
                                    break;
                                case 7:
                                    settingsService.showSettings(user);
                                    break;
                                case 8:
                                    System.out.println("Logout successful!");
                                    user = null;
                                    break;
                                default:
                                    System.out.println("Invalid choice!");
                            }

                            if (user == null) {
                                break;
                            }
                        }
                    }
                    break;

                case 3:
                    System.out.println("Thank you!");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}