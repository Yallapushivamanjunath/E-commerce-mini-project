package com.assignment.productmgmt.comparator;

import java.util.Comparator;

import com.assignment.productmgmt.model.ProductClass;

public class NameComparator implements Comparator<ProductClass> {
	public int compare(ProductClass p1, ProductClass p2) {
		return  p1.getname().compareToIgnoreCase(p2.getname());
	}
	

}
