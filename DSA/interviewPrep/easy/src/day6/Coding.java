package day6;

import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/*

A banking application receives an array of customer IDs representing completed transactions.
Some customers perform multiple transactions.

int[] customerIds = {101, 102, 101, 103, 102, 101};

Implement the following method:
static Map<Integer, Integer> countTransactions(int[] arr)

Requirements:
- Count the number of transactions performed by each customer.
- Return each customer ID with its transaction count.
- Handle an empty array.
- Do not use nested loops.

Expected output:
{101=3, 102=2, 103=1}

 */

public class Coding {

    public static void main(String[] args) {

        int[] customerIds = {101, 102, 101, 103, 102, 101};;

        System.out.println(countTransactions(customerIds));


    }

    // implement the following method:
    static Map<Integer, Integer> countTransactions(int[] arr) {

        if (arr == null || arr.length == 0) return Collections.emptyMap();

        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }

        return map;
    }
}
