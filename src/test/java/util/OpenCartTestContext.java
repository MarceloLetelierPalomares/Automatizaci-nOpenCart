package util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Contexto compartido entre steps (credenciales, producto en compra, wish list, etc.).
 */
public final class OpenCartTestContext {

    private static String registeredEmail;
    private static String registeredPassword;
    private static String productName;
    private static String productPrice;
    private static int productQuantity = 1;
    private static final List<String> wishlistProducts = new ArrayList<>();

    private OpenCartTestContext() {
    }

    public static void setRegisteredCredentials(String email, String password) {
        registeredEmail = email;
        registeredPassword = password;
    }

    public static String getRegisteredEmail() {
        return registeredEmail;
    }

    public static String getRegisteredPassword() {
        return registeredPassword;
    }

    public static void setProductName(String name) {
        productName = name;
    }

    public static String getProductName() {
        return productName;
    }

    public static void setProductPrice(String price) {
        productPrice = price;
    }

    public static String getProductPrice() {
        return productPrice;
    }

    public static void setProductQuantity(int quantity) {
        productQuantity = quantity;
    }

    public static int getProductQuantity() {
        return productQuantity;
    }

    public static void clearWishlistProducts() {
        wishlistProducts.clear();
    }

    public static void addWishlistProduct(String producto) {
        wishlistProducts.add(producto);
    }

    public static List<String> getWishlistProducts() {
        return Collections.unmodifiableList(wishlistProducts);
    }
}
