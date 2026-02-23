package spg;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;

public class Collection {

	public static void main(String[] args) {
		HashSet<Integer> hs=new HashSet();
		hs.add(1);
		hs.add(2);
		hs.add(3);
		hs.add(4);
		hs.add(5);
		
		System.out.println(hs);
		HashSet<Integer> hs1=new HashSet();
		hs1.add(3);
		hs1.add(4);
		hs1.add(5);
		
//		System.out.println(hs1);
//		hs.addAll(hs1);
//		System.out.println(hs);
//		hs.retainAll(hs1);
//		System.out.println(hs);
		hs.containsAll(hs1);
		System.out.println(hs);
		hs.removeAll(hs1);
		System.out.println(hs);
		
		
		
		
		
	}

}
