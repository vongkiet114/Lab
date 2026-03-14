/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package views;

import java.util.Map;
import models.Product;
import models.ProductCategory;
import services.ProductService;

/**
 *
 * @author vongk
 */
public class ProductMain {

    public static void main(String[] args) {
        ProductService service = new ProductService();

        service.addProduct(new Product("P01", "Bánh mì", 15000, ProductCategory.FOOD));
        service.addProduct(new Product("P02", "Laptop Gaming", 25000000, ProductCategory.ELECTRONIC));
        service.addProduct(new Product("P03", "Áo thun Polo", 350000, ProductCategory.CLOTHING));
        service.addProduct(new Product("P04", "Sữa tươi", 45000, ProductCategory.FOOD));
        service.addProduct(new Product("P05", "Chuột không dây", 1200000, ProductCategory.ELECTRONIC));
        service.addProduct(new Product("P06", "Quần Jean", 550000, ProductCategory.CLOTHING));
        service.addProduct(new Product("P07", "Mì gói", 5000, ProductCategory.FOOD));
        service.addProduct(new Product("P08", "Tai nghe G Pro X", 3200000, ProductCategory.ELECTRONIC));

        System.out.println("========== DANH SÁCH SẢN PHẨM ==========");
        service.getAll().forEach(System.out::println);

        System.out.println("\n========== THỐNG KÊ SẢN PHẨM ==========");
        Map<ProductCategory, Integer> countMap = service.countByCategory();
        Map<ProductCategory, Double> priceMap = service.sumPriceByCategory();

        for (Map.Entry<ProductCategory, Integer> entry : countMap.entrySet()) {
            ProductCategory cat = entry.getKey();
            Integer count = entry.getValue();
            Double totalValue = priceMap.get(cat);

            System.out.println("Loại: " + cat);
            System.out.println("   + Số lượng: " + count);
            System.out.println("   + Tổng giá trị: " + String.format("%.2f", totalValue));
            System.out.println("---------------------------------------");
        }
    }
}
