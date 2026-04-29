
package com.assignment.productmgmt.model;
import java.util.Objects;

public  class ProductClass implements Comparable<ProductClass>{
	private int id;
	private String name;
	private double price;
	private double rating;
	private String category;
	
	//getters method

	public int getid() {
		return id;
	}
	public String getname() {
		return name;
	}
	public double getprice() {
		return price;
	}
	public double getrating() {
		return rating;
	}
	public String getcategory() {
		return category;
	}
	
	//constructors
	
	public ProductClass(int id,String name,double price, double rating, String category ) {
		this.id=id;
		this.name=name;
		this.price=price;
		this.rating=rating;
		this.category=category;
	}
	
	//tostring
	
	public String toString() {

		    return id + " | " + name + " | " + price + " | " + rating + " | " + category;
		}
	//equals
	
	public boolean equals(Object o) {
		if(this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		};
		ProductClass product=(ProductClass) o;
		return id==product.id;
	}
	
	//hashcode
	public int hashCode() {
		return Integer.hashCode(id);
	}
	
	//compareto
	
	public int compareTo(ProductClass o) {
		return Double.compare(this.price,o.price);
	}
	

}