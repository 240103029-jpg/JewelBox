package com.jewelbox.model;

public class User {
    private int id;
    private String username;
    private String email;
    private String password;
    private boolean isVIP;
    private double totalSpent;

    public User() {}

    public User(int id, String username, String email) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.isVIP = false;
        this.totalSpent = 0.0;
    }

    // Геттеры и сеттеры
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public boolean isVIP() { return isVIP; }
    public void setVIP(boolean VIP) { isVIP = VIP; }

    public double getTotalSpent() { return totalSpent; }
    public void setTotalSpent(double totalSpent) { this.totalSpent = totalSpent; }

    public void addPurchase(double amount) {
        this.totalSpent += amount;
        if (this.totalSpent >= 1000 && !this.isVIP) {
            this.isVIP = true;
            System.out.println(username + " теперь VIP клиент!");
        }
    }
}