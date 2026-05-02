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
public class CharSortingDescending implements Comparator<Character> {

    TreeMap<Character, Integer> wordCount = new TreeMap();

    public CharSortingDescending(TreeMap<Character, Integer> wordCount) {
        this.wordCount = wordCount;
    }

    @Override
    public int compare(Character o1, Character o2) {

        if (wordCount.get(o1) < wordCount.get(o2)) {
            return 1;
        } else {
            return -1;
        }
    }

}
