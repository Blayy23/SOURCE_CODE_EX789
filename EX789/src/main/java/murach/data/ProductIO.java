package murach.data;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.StringTokenizer;
import murach.business.Product;

public class ProductIO {

    private static Product parseProduct(String line) {
        if (line == null || line.trim().isEmpty()) {
            return null;
        }
        StringTokenizer t = new StringTokenizer(line, "|");
        if (t.countTokens() < 3) {
            return null;
        }
        String code = t.nextToken().trim();
        String description = t.nextToken().trim();
        double price = Double.parseDouble(t.nextToken().trim());
        return new Product(code, description, price);
    }

    public static Product getProduct(String code, String filepath) {
        if (code == null) {
            return null;
        }
        try (BufferedReader in = new BufferedReader(new FileReader(filepath))) {
            String line = in.readLine();
            while (line != null) {
                Product p = parseProduct(line);
                if (p != null && code.equalsIgnoreCase(p.getCode())) {
                    return p;
                }
                line = in.readLine();
            }
            return null;
        } catch (IOException e) {
            System.err.println(e);
            return null;
        }
    }

    public static ArrayList<Product> getProducts(String filepath) {
        ArrayList<Product> products = new ArrayList<Product>();
        try (BufferedReader in = new BufferedReader(new FileReader(filepath))) {
            String line = in.readLine();
            while (line != null) {
                Product p = parseProduct(line);
                if (p != null) {
                    products.add(p);
                }
                line = in.readLine();
            }
            return products;
        } catch (IOException e) {
            System.err.println(e);
            return products;
        }
    }
}
