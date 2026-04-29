package com.assignment.productmgmt.comparator;

import java.util.Comparator;

import com.assignment.productmgmt.model.ProductClass;

public class PriceComparator implements Comparator<ProductClass>{
	public int compare(ProductClass p1,ProductClass p2) {
		if(p1.getprice()==p2.getprice()) {
			return Double.compare(p1.getrating(), p2.getrating());
		}
		else {
			return Double.compare(p1.getprice(),p2.getprice());
		}
	}

}