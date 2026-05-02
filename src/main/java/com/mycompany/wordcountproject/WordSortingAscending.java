/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.wordcountproject;

import java.util.Comparator;
import java.util.TreeMap;

/**
 *
 * @author ishas
 */
public class WordSortingAscending implements Comparator<String> {

    TreeMap<String, Integer> wordCount = new TreeMap();

    public WordSortingAscending(TreeMap<String, Integer> wordCount) {
        this.wordCount = wordCount;
    }

    @Override
    public int compare(String o1, String o2) {

        if (wordCount.get(o1) > wordCount.get(o2)) {
            return 1;
        } else {
            return -1;
        }
    }

}

    
    

