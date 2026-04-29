package com.assignment.productmgmt.app;
import java.util.List;
import java.util.Map;

import com.assignment.productmgmt.model.ProductClass;
import com.assignment.productmgmt.service.ProductServiceClass;

public class MainAppClass {

	    public static void main(String[] args) {

	        ProductServiceClass service = new ProductServiceClass();

	        // 1. Add products
	        service.addProducts();

	        // 2. Print original list
	        List<ProductClass> originalList = service.getProductList();
	        service.printProducts("Original Product List", originalList);

	        // 3. Remove duplicates
	        List<ProductClass> uniqueList = service.removeDuplicates();
	        service.printProducts("After Removing Duplicates", uniqueList);

	        // 4. Sort by price
	        service.sortByPrice(uniqueList);
	        service.printProducts("Sorted by Price", uniqueList);

	        // 5. Sort by rating
	        service.sortByRating(uniqueList);
	        service.printProducts("Sorted by Rating", uniqueList);

	        // 6. Sort by name
	        service.sortByName(uniqueList);
	        service.printProducts("Sorted by Name", uniqueList);

	        // 7. Sort by price then rating
	        service.sortByPriceThenRating(uniqueList);
	        service.printProducts("Sorted by Price then Rating", uniqueList);

	        // 8. Filter by price
	        List<ProductClass> priceFiltered = service.filterByPrice(5000);
	        service.printProducts("Filter: Price > 5000", priceFiltered);

	        // 9. Filter by rating
	        List<ProductClass> ratingFiltered = service.filterByRating(4.0);
	        service.printProducts("Filter: Rating > 4", ratingFiltered);

	        // 10. Filter by category
	        List<ProductClass> categoryFiltered = service.filterByCategory("Electronics");
	        service.printProducts("Filter: Category = Electronics", categoryFiltered);

	        // 11. Highest priced product
	        System.out.println("\n--- Highest Priced Product ---");
	        System.out.println(service.getHighestPricedProduct());

	        // 12. Lowest rated product
	        System.out.println("\n--- Lowest Rated Product ---");
	        System.out.println(service.getLowestRatedProduct());

	        // 13. Group by category
	        System.out.println("\n--- Grouped by Category ---");
	        Map<String, List<ProductClass>> grouped = service.groupByCategory();

	        for (String category : grouped.keySet()) {
	            System.out.println(category + " : " + grouped.get(category));
	        }
	    }
}