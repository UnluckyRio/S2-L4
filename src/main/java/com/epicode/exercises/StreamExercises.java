package com.epicode.exercises;

import com.epicode.model.Customer;
import com.epicode.model.Order;
import com.epicode.model.Product;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Classe che contiene tutti gli esercizi con Stream API e Lambda Expressions
 */
public class StreamExercises {

    /**
     * Esercizio #1: Raggruppare gli ordini per cliente utilizzando Stream e Lambda Expressions.
     * Crea una mappa in cui la chiave è il cliente e il valore è una lista di ordini effettuati da quel cliente.
     * 
     * @param orders lista di ordini
     * @return mappa con cliente come chiave e lista di ordini come valore
     */
    public static Map<Customer, List<Order>> groupOrdersByCustomer(List<Order> orders) {
        return orders.stream()
                .collect(Collectors.groupingBy(Order::getCustomer));
    }

    /**
     * Esercizio #2: Dato un elenco di ordini, calcola il totale delle vendite per ogni cliente 
     * utilizzando Stream e Lambda Expressions.
     * Crea una mappa in cui la chiave è il cliente e il valore è l'importo totale dei suoi acquisti.
     * 
     * @param orders lista di ordini
     * @return mappa con cliente come chiave e totale vendite come valore
     */
    public static Map<Customer, Double> calculateTotalSalesByCustomer(List<Order> orders) {
        return orders.stream()
                .collect(Collectors.groupingBy(
                    Order::getCustomer,
                    Collectors.summingDouble(Order::getTotalAmount)
                ));
    }

    /**
     * Esercizio #3: Dato un elenco di prodotti, trova i prodotti più costosi utilizzando Stream e Lambda Expressions.
     * 
     * @param products lista di prodotti
     * @return lista dei prodotti con il prezzo massimo
     */
    public static List<Product> findMostExpensiveProducts(List<Product> products) {
        if (products.isEmpty()) {
            return new ArrayList<>();
        }
        
        // Trova il prezzo massimo
        double maxPrice = products.stream()
                .mapToDouble(Product::getPrice)
                .max()
                .orElse(0.0);
        
        // Filtra tutti i prodotti con il prezzo massimo
        return products.stream()
                .filter(product -> product.getPrice() == maxPrice)
                .collect(Collectors.toList());
    }

    /**
     * Esercizio #4: Dato un elenco di ordini, calcola la media degli importi degli ordini 
     * utilizzando Stream e Lambda Expressions.
     * 
     * @param orders lista di ordini
     * @return media degli importi degli ordini
     */
    public static OptionalDouble calculateAverageOrderAmount(List<Order> orders) {
        return orders.stream()
                .mapToDouble(Order::getTotalAmount)
                .average();
    }

    /**
     * Esercizio #5: Dato un elenco di prodotti, raggruppa i prodotti per categoria e calcola 
     * la somma degli importi per ogni categoria utilizzando Stream e Lambda Expressions.
     * 
     * @param products lista di prodotti
     * @return mappa con categoria come chiave e somma importi come valore
     */
    public static Map<String, Double> groupProductsByCategoryAndSum(List<Product> products) {
        return products.stream()
                .collect(Collectors.groupingBy(
                    Product::getCategory,
                    Collectors.summingDouble(Product::getPrice)
                ));
    }

    /**
     * Metodo di utilità per stampare una mappa in modo formattato
     * 
     * @param map mappa da stampare
     * @param title titolo da visualizzare
     */
    public static <K, V> void printMap(Map<K, V> map, String title) {
        System.out.println("\n=== " + title + " ===");
        map.forEach((key, value) -> 
            System.out.println(key + " -> " + value)
        );
    }

    /**
     * Metodo di utilità per stampare una lista in modo formattato
     * 
     * @param list lista da stampare
     * @param title titolo da visualizzare
     */
    public static <T> void printList(List<T> list, String title) {
        System.out.println("\n=== " + title + " ===");
        list.forEach(System.out::println);
    }
}