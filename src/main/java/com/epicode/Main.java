package com.epicode;

import com.epicode.exercises.StreamExercises;
import com.epicode.model.Customer;
import com.epicode.model.Order;
import com.epicode.model.Product;

import java.time.LocalDate;
import java.util.*;

/**
 * Classe principale per testare tutti gli esercizi con Stream API e Lambda Expressions
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== ESERCIZI STREAM API E LAMBDA EXPRESSIONS ===\n");

        // Creazione dati di esempio
        List<Product> products = createSampleProducts();
        List<Customer> customers = createSampleCustomers();
        List<Order> orders = createSampleOrders(products, customers);

        // Esercizio #1: Raggruppare ordini per cliente
        System.out.println("ESERCIZIO #1: Raggruppamento ordini per cliente");
        Map<Customer, List<Order>> ordersByCustomer = StreamExercises.groupOrdersByCustomer(orders);
        StreamExercises.printMap(ordersByCustomer, "Ordini raggruppati per cliente");

        // Esercizio #2: Calcolare totale vendite per cliente
        System.out.println("\nESERCIZIO #2: Totale vendite per cliente");
        Map<Customer, Double> salesByCustomer = StreamExercises.calculateTotalSalesByCustomer(orders);
        StreamExercises.printMap(salesByCustomer, "Totale vendite per cliente");

        // Esercizio #3: Trovare prodotti più costosi
        System.out.println("\nESERCIZIO #3: Prodotti più costosi");
        List<Product> mostExpensiveProducts = StreamExercises.findMostExpensiveProducts(products);
        StreamExercises.printList(mostExpensiveProducts, "Prodotti più costosi");

        // Esercizio #4: Calcolare media importi ordini
        System.out.println("\nESERCIZIO #4: Media importi ordini");
        OptionalDouble averageAmount = StreamExercises.calculateAverageOrderAmount(orders);
        if (averageAmount.isPresent()) {
            System.out.printf("Media importi ordini: %.2f€%n", averageAmount.getAsDouble());
        } else {
            System.out.println("Nessun ordine presente per calcolare la media");
        }

        // Esercizio #5: Raggruppare prodotti per categoria e sommare importi
        System.out.println("\nESERCIZIO #5: Somma importi per categoria");
        Map<String, Double> sumByCategory = StreamExercises.groupProductsByCategoryAndSum(products);
        StreamExercises.printMap(sumByCategory, "Somma importi per categoria");

        System.out.println("\n=== FINE ESERCIZI ===");
    }

    /**
     * Crea una lista di prodotti di esempio
     */
    private static List<Product> createSampleProducts() {
        return Arrays.asList(
            new Product(1L, "Laptop Dell XPS", "Electronics", 1299.99),
            new Product(2L, "iPhone 15", "Electronics", 999.99),
            new Product(3L, "Maglietta Nike", "Clothing", 29.99),
            new Product(4L, "Jeans Levi's", "Clothing", 79.99),
            new Product(5L, "Scarpe Adidas", "Clothing", 89.99),
            new Product(6L, "Tablet Samsung", "Electronics", 399.99),
            new Product(7L, "Libro Java Programming", "Books", 45.99),
            new Product(8L, "Romanzo Fantasy", "Books", 12.99),
            new Product(9L, "Cuffie Sony", "Electronics", 199.99),
            new Product(10L, "Zaino da viaggio", "Accessories", 59.99)
        );
    }

    /**
     * Crea una lista di clienti di esempio
     */
    private static List<Customer> createSampleCustomers() {
        return Arrays.asList(
            new Customer(1L, "Mario Rossi", 2),
            new Customer(2L, "Giulia Bianchi", 1),
            new Customer(3L, "Luca Verdi", 3),
            new Customer(4L, "Anna Neri", 1),
            new Customer(5L, "Paolo Gialli", 2)
        );
    }

    /**
     * Crea una lista di ordini di esempio
     */
    private static List<Order> createSampleOrders(List<Product> products, List<Customer> customers) {
        return Arrays.asList(
            // Ordini per Mario Rossi
            new Order(1L, "Delivered", LocalDate.of(2024, 1, 15), LocalDate.of(2024, 1, 20),
                    Arrays.asList(products.get(0), products.get(6)), customers.get(0)),
            new Order(2L, "Shipped", LocalDate.of(2024, 1, 25), LocalDate.of(2024, 1, 30),
                    Arrays.asList(products.get(2), products.get(4)), customers.get(0)),

            // Ordini per Giulia Bianchi
            new Order(3L, "Delivered", LocalDate.of(2024, 1, 10), LocalDate.of(2024, 1, 15),
                    Arrays.asList(products.get(1), products.get(8)), customers.get(1)),
            new Order(4L, "Processing", LocalDate.of(2024, 2, 1), null,
                    Arrays.asList(products.get(7)), customers.get(1)),

            // Ordini per Luca Verdi
            new Order(5L, "Delivered", LocalDate.of(2024, 1, 20), LocalDate.of(2024, 1, 25),
                    Arrays.asList(products.get(5), products.get(9)), customers.get(2)),

            // Ordini per Anna Neri
            new Order(6L, "Shipped", LocalDate.of(2024, 2, 5), LocalDate.of(2024, 2, 10),
                    Arrays.asList(products.get(3), products.get(2), products.get(4)), customers.get(3)),

            // Ordini per Paolo Gialli
            new Order(7L, "Delivered", LocalDate.of(2024, 1, 30), LocalDate.of(2024, 2, 5),
                    Arrays.asList(products.get(0), products.get(1), products.get(8)), customers.get(4))
        );
    }
}