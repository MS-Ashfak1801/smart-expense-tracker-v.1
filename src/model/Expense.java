package model;

public class Expense {

    private int id;
    private double amount;
    private int userId;
    private String category;

    public Expense() {
    }

    public Expense(int id, double amount, int userId, String category) {
        this.id = id;
        this.amount = amount;
        this.userId = userId;
        this.category = category;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}