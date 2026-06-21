import dao.ExpenseDAO;
import dao.IncomeDAO;
import dao.UserDAO;
import model.Expense;
import model.Income;
import model.User;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        UserDAO userDAO = new UserDAO();
        IncomeDAO incomeDAO = new IncomeDAO();
        ExpenseDAO expenseDAO = new ExpenseDAO();

        while (true) {

            System.out.println("\n===== SMART EXPENSE TRACKER =====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Forgot Password");
            System.out.println("4. Exit");
            System.out.println("Enter Choice : ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    User user = new User();

                    System.out.print("Enter Username (0 to Back): ");
                    String registerUsername = sc.nextLine();

                    if (registerUsername.equals("0")) {
                        break;
                    }

                    user.setUsername(registerUsername);

                    String password;

                    while (true) {

                        System.out.print("Enter Password: ");
                        password = sc.nextLine();

                        if (password.length() >= 8) {
                            break;
                        }

                        System.out.println(
                                "Password Must Be At Least 8 Characters."
                        );
                    }

                    user.setPassword(password);

                    String mobile;

                    while (true) {

                        System.out.print("Enter Mobile Number: ");
                        mobile = sc.nextLine();

                        if (mobile.matches("[6-9]\\d{9}")) {
                            break;
                        }

                        System.out.println(
                                "Invalid Mobile Number! Enter Valid 10 Digits."
                        );
                    }

                    user.setMobile(mobile);

                    System.out.print("Enter Favorite Color: ");
                    user.setFavoriteColor(sc.nextLine());


                    break;

                case 2:

                    System.out.print("Enter Username (0 to Back): ");
                    String username = sc.nextLine();

                    if (username.equals("0")) {
                        break;
                    }

                    System.out.print("Enter Password: ");
                    String loginPassword = sc.nextLine();

                    int loggedInUserId =
                            userDAO.login(username, loginPassword);

                    if (loggedInUserId != -1) {

                        while (true) {

                            System.out.println("\n===== DASHBOARD =====");
                            System.out.println("1. Add Income");
                            System.out.println("2. Add Expense");
                            System.out.println("3. View Income");
                            System.out.println("4. View Expense");
                            System.out.println("5. Show Balance");
                            System.out.println("6. Delete Expense");
                            System.out.println("7. Delete Income");
                            System.out.println("8. Update Income");
                            System.out.println("9. Update Expense");
                            System.out.println("10. Expense Report");
                            System.out.println("11. Income Report");
                            System.out.println("12. Full Financial Report");
                            System.out.println("13. Logout");
                            System.out.print("Enter Choice: ");

                            int dashboardChoice =
                                    sc.nextInt();

                            switch (dashboardChoice) {

                                case 1:

                                    System.out.print(
                                            "Enter Income Amount: ");

                                    double incomeAmount =
                                            sc.nextDouble();
                                    if (incomeAmount == 0) {

                                        break;
                                    }

                                    Income income =
                                            new Income();

                                    income.setAmount(incomeAmount);
                                    income.setUserId(loggedInUserId);

                                    incomeDAO.addIncome(income);

                                    incomeDAO.viewIncome(loggedInUserId);

                                    System.out.println("\nPress Enter To Continue...");
                                    sc.nextLine();
                                    sc.nextLine();

                                    break;

                                case 2:

                                    System.out.print(
                                            "Enter Expense Amount: ");

                                    double expenseAmount =
                                            sc.nextDouble();

                                    if (expenseAmount == 0) {

                                        break;
                                    }
                                    sc.nextLine();

                                    System.out.print(
                                            "Enter Category: ");

                                    String category =
                                            sc.nextLine();

                                    Expense expense =
                                            new Expense();

                                    expense.setAmount(expenseAmount);
                                    expense.setCategory(category);
                                    expense.setUserId(loggedInUserId);

                                    expenseDAO.addExpense(expense);
                                    expenseDAO.viewExpense(loggedInUserId);
                                    System.out.println("\nPress Enter To Continue...");
                                    sc.nextLine();

                                    break;


                                case 3:

                                    incomeDAO.viewIncome(loggedInUserId);

                                    System.out.println("\nPress Enter To Continue...");
                                    sc.nextLine();
                                    sc.nextLine();

                                    break;


                                case 4:

                                    expenseDAO.viewExpense(loggedInUserId);

                                    System.out.println("\nPress Enter To Continue...");
                                    sc.nextLine();
                                    sc.nextLine();

                                    break;

                                case 5:

                                    double totalIncome =
                                            incomeDAO.getTotalIncome(loggedInUserId);

                                    double totalExpense =
                                            expenseDAO.getTotalExpense(loggedInUserId);

                                    double balance =
                                            totalIncome - totalExpense;

                                    System.out.println(
                                            "\n===== BALANCE =====");

                                    System.out.println(
                                            "Total Income : " + totalIncome);

                                    System.out.println(
                                            "Total Expense : " + totalExpense);

                                    System.out.println(
                                            "Balance : " + balance);
                                    if (totalExpense > totalIncome) {

                                        System.out.println("\nPress Enter To Continue...");
                                        sc.nextLine();
                                        sc.nextLine();
                                        System.out.println(
                                                "Overspent Amount : " +
                                                        (totalExpense - totalIncome));
                                    }

                                    break;

                                case 6:

                                    expenseDAO.viewExpense(loggedInUserId);

                                    expenseDAO.viewExpense(loggedInUserId);

                                    System.out.println("\nPress Enter To Continue...");
                                    sc.nextLine();
                                    sc.nextLine();
                                    int expenseId =
                                            sc.nextInt();

                                    if (expenseId == 0) {
                                        break;
                                    }

                                    expenseDAO.deleteExpense(
                                            expenseId,
                                            loggedInUserId

                                    );
                                    expenseDAO.viewExpense(loggedInUserId);
                                    break;
                                case 7:

                                    incomeDAO.viewIncome(loggedInUserId);

                                    System.out.print(
                                            "\nEnter Income ID To Delete (0 to Back): ");

                                    int incomeId =
                                            sc.nextInt();

                                    if (incomeId == 0) {
                                        break;
                                    }

                                    incomeDAO.deleteIncome(
                                            incomeId,
                                            loggedInUserId
                                    );

                                    incomeDAO.viewIncome(loggedInUserId);

                                    System.out.println("\nPress Enter To Continue...");
                                    sc.nextLine();
                                    break;
                                case 8:

                                    incomeDAO.viewIncome(loggedInUserId);

                                    System.out.print(
                                            "\nEnter Income ID To Update (0 to Back): ");

                                    int updateIncomeId =
                                            sc.nextInt();

                                    if (updateIncomeId == 0) {
                                        break;
                                    }

                                    System.out.print(
                                            "Enter New Amount: ");

                                    double newAmount =
                                            sc.nextDouble();

                                    incomeDAO.updateIncome(
                                            updateIncomeId,
                                            newAmount,
                                            loggedInUserId
                                    );

                                    incomeDAO.viewIncome(loggedInUserId);

                                    System.out.println("\nPress Enter To Continue...");
                                    sc.nextLine();
                                    sc.nextLine();
                                    break;
                                case 9:

                                    expenseDAO.viewExpense(loggedInUserId);

                                    expenseDAO.viewExpense(loggedInUserId);

                                    System.out.println("\nPress Enter To Continue...");
                                    sc.nextLine();

                                    int updateExpenseId =
                                            sc.nextInt();

                                    if (updateExpenseId == 0) {
                                        break;
                                    }

                                    System.out.print(
                                            "Enter New Amount: ");

                                    double newExpenseAmount =
                                            sc.nextDouble();

                                    sc.nextLine();

                                    System.out.print(
                                            "Enter New Category: ");

                                    String newCategory =
                                            sc.nextLine();

                                    expenseDAO.updateExpense(
                                            updateExpenseId,
                                            newExpenseAmount,
                                            newCategory,
                                            loggedInUserId
                                    );
                                    expenseDAO.viewExpense(loggedInUserId);

                                    break;
                                case 10:

                                    expenseDAO.expenseReport(loggedInUserId);

                                    System.out.println("\nPress Enter To Continue...");
                                    sc.nextLine();
                                    sc.nextLine();

                                    break;
                                case 11:

                                    incomeDAO.incomeReport(loggedInUserId);

                                    System.out.println("\nPress Enter To Continue...");
                                    sc.nextLine();
                                    sc.nextLine();

                                    break;
                                case 12:

                                    double totalIncomeReport =
                                            incomeDAO.getTotalIncome(loggedInUserId);

                                    double totalExpenseReport =
                                            expenseDAO.getTotalExpense(loggedInUserId);

                                    double balanceReport =
                                            totalIncomeReport - totalExpenseReport;

                                    System.out.println(
                                            "\n===== FULL FINANCIAL REPORT =====");

                                    System.out.println(
                                            "Total Income : " + totalIncomeReport);

                                    System.out.println(
                                            "Total Expense : " + totalExpenseReport);

                                    System.out.println(
                                            "Balance : " + balanceReport);

                                    System.out.println(
                                            "\n===== CATEGORY WISE EXPENSE =====");

                                    expenseDAO.categoryReport(
                                            loggedInUserId);

                                    break;
                                case 13:

                                    System.out.println(
                                            "Logged Out Successfully");

                                    break;

                                default:

                                    System.out.println(
                                            "Invalid Choice");
                            }

                            if (dashboardChoice == 13) {
                                break;
                            }
                        }
                    }

                    break;
                case 3:

                    System.out.print("Enter Username: ");
                    String forgotUser = sc.nextLine();

                    System.out.print("Enter Favorite Color: ");
                    String favoriteColor = sc.nextLine();

                    System.out.print("Enter New Password: ");
                    String forgotNewPassword = sc.nextLine();

                    userDAO.forgotPassword(
                            forgotUser,
                            favoriteColor,
                            forgotNewPassword
                    );
                    break;
                case 4:

                    System.out.println("Thank You...");
                    System.exit(0);

                default:

                    System.out.println("Invalid Choice");
            }
        }
    }
}