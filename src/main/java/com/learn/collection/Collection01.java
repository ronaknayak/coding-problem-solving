package com.learn.collection;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Collection01 {

    public static void main(String[] args) {
        Collection01 collection = new Collection01();

        collection.unionAndIntersection();

        collection.getCountOfUniqueWords();
    }

    public void unionAndIntersection() {

        Set<Integer> A = new HashSet<>(Arrays.asList(2, 4, 6, 8, 10));

        Set<Integer> B = new HashSet<>(Arrays.asList(1, 2, 3, 4, 5));

        System.out.println("A: " + A);
        System.out.println("B: " + B);

        /*
         * Union: Set of members that belong to set A "or" set B.
         */
        Set<Integer> union = new HashSet<>();
        union.addAll(A);
        union.addAll(B);
        System.out.println(union);

        /*
         * Intersection: Set of members that belong to set A "and" set B.
         */
        Set<Integer> intersection = new HashSet<>();
        intersection.addAll(A);
        intersection.retainAll(B);
        System.out.println(intersection);

        /*
         * Difference: Set of members that belong set A "and not" set B.
         */
        Set<Integer> difference = new HashSet<> ();
        difference.addAll(A);
        difference.removeAll(B);
        System.out.println(difference);

        Set<Integer> C = new HashSet<>();
        C.addAll(Arrays.asList(2, 4, 6, 8, 10));

        Set<Integer> D = new HashSet<Integer>();
        D.addAll(Arrays.asList(8, 2, 10));

        /*
         * Subset: Whether members of D subset of members of C.
         */
        boolean isSubset = C.containsAll(D);
        System.out.println(isSubset);
    }

    // Restriction: To use only one loop.
    public void getCountOfUniqueWords() {

        String input = "India is my country and India is great country";
        String[] array = input.split(" ");

        Set<String> uniqueElements = new HashSet<>();
        Set<String> duplicates = new HashSet<>();

        for (int i = 0; i < array.length; i++) {
            if (!uniqueElements.add(array[i])) {
                duplicates.add(array[i]);
            }
        }
        uniqueElements.removeAll(duplicates);
        System.out.println("Total unique words = " + uniqueElements.size());
    }
}
