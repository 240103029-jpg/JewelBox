package com.jewelbox.database;

import java.sql.*;

public class DatabaseConnection {
    private static final String URL = "jdbc:sqlite:jewelbox.db";
    private static Connection connection;

    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            connection = DriverManager.getConnection(URL);
        }
        return connection;
    }

    public static void initialize() {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {

            // Таблица пользователей
            String createUsersTable = """
                CREATE TABLE IF NOT EXISTS users (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    username TEXT NOT NULL UNIQUE,
                    email TEXT NOT NULL UNIQUE,
                    password TEXT NOT NULL,
                    is_vip BOOLEAN DEFAULT 0,
                    total_spent REAL DEFAULT 0.0,
                    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
                )
                """;

            // Таблица украшений
            String createJewelryTable = """
                CREATE TABLE IF NOT EXISTS jewelry (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    name TEXT NOT NULL,
                    type TEXT NOT NULL,
                    material TEXT NOT NULL,
                    price REAL NOT NULL,
                    description TEXT,
                    image_path TEXT,
                    stock_quantity INTEGER DEFAULT 10,
                    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
                )
                """;

            // Таблица заказов
            String createOrdersTable = """
                CREATE TABLE IF NOT EXISTS orders (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    user_id INTEGER NOT NULL,
                    total_amount REAL NOT NULL,
                    status TEXT DEFAULT 'PENDING',
                    shipping_address TEXT,
                    payment_method TEXT,
                    order_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                    FOREIGN KEY (user_id) REFERENCES users(id)
                )
                """;

            // Таблица элементов заказа
            String createOrderItemsTable = """
                CREATE TABLE IF NOT EXISTS order_items (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    order_id INTEGER NOT NULL,
                    jewelry_id INTEGER NOT NULL,
                    quantity INTEGER NOT NULL,
                    unit_price REAL NOT NULL,
                    FOREIGN KEY (order_id) REFERENCES orders(id),
                    FOREIGN KEY (jewelry_id) REFERENCES jewelry(id)
                )
                """;

            stmt.execute(createUsersTable);
            stmt.execute(createJewelryTable);
            stmt.execute(createOrdersTable);
            stmt.execute(createOrderItemsTable);

            // Добавляем тестовые данные, если таблицы пустые
            insertSampleData();

            System.out.println("База данных инициализирована успешно!");

        } catch (SQLException e) {
            System.err.println("Ошибка инициализации базы данных: " + e.getMessage());
        }
    }

    private static void insertSampleData() {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {

            // Проверяем есть ли уже данные
            ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM jewelry");
            if (rs.next() && rs.getInt(1) == 0) {
                // Добавляем тестовые украшения
                String insertJewelry = """
                    INSERT INTO jewelry (name, type, material, price, description) VALUES
                    ('Кольцо Афродита', 'ring', 'gold', 299.99, 'Золотое кольцо с бриллиантом'),
                    ('Серьги Лунный свет', 'earrings', 'silver', 149.99, 'Серебряные серьги с фианитами'),
                    ('Браслет Вечность', 'bracelet', 'platinum', 599.99, 'Платиновый браслет'),
                    ('Колье Королева', 'necklace', 'gold', 399.99, 'Золотое колье с жемчугом'),
                    ('Кольцо Мечта', 'ring', 'silver', 89.99, 'Серебряное кольцо'),
                    ('Серьги Звезда', 'earrings', 'gold', 249.99, 'Золотые серьги'),
                    ('Цепочка Ангел', 'necklace', 'silver', 129.99, 'Серебряная цепочка'),
                    ('Браслет Дружба', 'bracelet', 'silver', 79.99, 'Серебряный браслет')
                    """;

                stmt.execute(insertJewelry);
                System.out.println("Добавлены тестовые украшения");
            }

            // Проверяем есть ли пользователи
            rs = stmt.executeQuery("SELECT COUNT(*) FROM users");
            if (rs.next() && rs.getInt(1) == 0) {
                // Добавляем тестового пользователя
                String insertUser = """
                    INSERT INTO users (username, email, password, is_vip) VALUES
                    ('testuser', 'test@example.com', 'password123', 0)
                    """;

                stmt.execute(insertUser);
                System.out.println("Добавлен тестовый пользователь");
            }

        } catch (SQLException e) {
            System.err.println("Ошибка добавления тестовых данных: " + e.getMessage());
        }
    }

    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("Соединение с базой данных закрыто");
            }
        } catch (SQLException e) {
            System.err.println("Ошибка при закрытии соединения: " + e.getMessage());
        }
    }
}