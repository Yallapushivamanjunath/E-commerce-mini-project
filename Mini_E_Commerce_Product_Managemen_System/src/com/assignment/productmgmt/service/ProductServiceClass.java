package com.assignment.productmgmt.service;
	import com.assignment.productmgmt.model.ProductClass;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.assignment.productmgmt.comparator.*;

	public class ProductServiceClass {

	    private List<ProductClass> productList = new ArrayList<>();

	    // 1. Add Products
	    public void addProducts() {
	        productList.add(new ProductClass(1, "Phone", 10000, 4.5, "Electronics"));
	        productList.add(new ProductClass(2, "Laptop", 80000, 4.8, "Electronics"));
	        productList.add(new ProductClass(3, "Shoes", 2000, 4.2, "Fashion"));
	        productList.add(new ProductClass(4, "Watch", 5000, 3.9, "Accessories"));
	        productList.add(new ProductClass(5, "Headphones", 1500, 4.1, "Electronics"));
	        productList.add(new ProductClass(1, "Phone Dup", 10000, 4.5, "Electronics")); // duplicate
	        productList.add(new ProductClass(6, "T-Shirt", 700, 3.5, "Fashion"));
	        productList.add(new ProductClass(7, "Tablet", 30000, 4.6, "Electronics"));
	        productList.add(new ProductClass(8, "Bag", 1200, 4.0, "Accessories"));
	    }

	    // 2. Print Products
	    public void printProducts(String title, List<ProductClass> list) {
	        System.out.println("\n--- " + title + " ---");
	        for (ProductClass p : list) {
	            System.out.println(p);
	        }
	    }

	    // 3. Remove Duplicates
	    public List<ProductClass> removeDuplicates() {
	        Set<ProductClass> set = new LinkedHashSet<>(productList);
	        return new ArrayList<>(set);
	    }

	    // 4. Sort by Price (Comparable)
	    public void sortByPrice(List<ProductClass> list) {
	        Collections.sort(list);
	    }

	    // 5. Sort by Rating
	    public void sortByRating(List<ProductClass> list) {
	        Collections.sort(list, new RatingComparator());
	    }

	    // 6. Sort by Name
	    public void sortByName(List<ProductClass> list) {
	        Collections.sort(list, new NameComparator());
	    }

	    // 7. Sort by Price then Rating
	    public void sortByPriceThenRating(List<ProductClass> list) {
	        Collections.sort(list, new PriceComparator());
	    }

	    // 8. Filter by Price
	    public List<ProductClass> filterByPrice(double price) {
	        List<ProductClass> result = new ArrayList<>();
	        for (ProductClass p : productList) {
	            if (p.getprice() > price) {
	                result.add(p);
	            }
	        }
	        return result;
	    }

	    // 9. Filter by Rating
	    public List<ProductClass> filterByRating(double rating) {
	        List<ProductClass> result = new ArrayList<>();
	        for (ProductClass p : productList) {
	            if (p.getrating() > rating) {
	                result.add(p);
	            }
	        }
	        return result;
	    }

	    // 10. Filter by Category
	    public List<ProductClass> filterByCategory(String category) {
	        List<ProductClass> result = new ArrayList<>();
	        for (ProductClass p : productList) {
	            if (p.getcategory().equalsIgnoreCase(category)) {
	                result.add(p);
	            }
	        }
	        return result;
	    }

	    // 11. Highest Priced Product
	    public ProductClass getHighestPricedProduct() {
	        ProductClass max = productList.get(0);
	        for (ProductClass p : productList) {
	            if (p.getprice() > max.getprice()) {
	                max = p;
	            }
	        }
	        return max;
	    }

	    // 12. Lowest Rated Product
	    public ProductClass getLowestRatedProduct() {
	        ProductClass min = productList.get(0);
	        for (ProductClass p : productList) {
	            if (p.getrating() < min.getrating()) {
	                min = p;
	            }
	        }
	        return min;
	    }

	    // 13. Group by Category
	    public Map<String, List<ProductClass>> groupByCategory() {
	        Map<String, List<ProductClass>> map = new HashMap<>();

	        for (ProductClass p : productList) {
	            String category = p.getcategory();

	            if (!map.containsKey(category)) {
	                map.put(category, new ArrayList<>());
	            }

	            map.get(category).add(p);
	        }

	        return map;
	    }

	    // Getter for main list
	    public List<ProductClass> getProductList() {
	        return productList;
	    }
	}