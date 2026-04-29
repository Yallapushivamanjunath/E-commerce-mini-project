package com.assignment.productmgmt.comparator;
import java.util.*;

import com.assignment.productmgmt.model.ProductClass;
public class RatingComparator implements Comparator<ProductClass> {
	public int compare(ProductClass p1,ProductClass p2) {
		return Double.compare( p2.getrating(),p1.getrating());
		
	}

}