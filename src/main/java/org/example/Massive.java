
package org.example;

import java.util.*;

public class Massive
{
    private int[] massive;
    private final Map<Integer, Integer> map;

    public Massive()
    {
        this.massive = new int[20];
        this.map = new HashMap<>();
        Random random = new Random();

        for (int i = 0; i < massive.length; i++)
        {
            massive[i] = random.nextInt(15) + 1;
            map.put(massive[i], map.getOrDefault(massive[i], 0) + 1);
        }
    }

//    public Massive(int size, int min, int max)
//    {
//        try
//        {
//            if(size <= 0)
//            {
//                throw new IllegalArgumentException("Ошибка ввода: ");
//            }
//
//            this.massive = new int[size];
//            this.map = new HashMap<>();
//            Random random = new Random();
//
//            for (int i = 0; i < massive.length; i++)
//            {
//                massive[i] = random.nextInt(max) + min;
//                map.put(massive[i], map.getOrDefault(massive[i], 0) + 1);
//            }
//        }
//
//        catch (Exception e)
//        {
//            e.printStackTrace();
//        }
//    }

    public void output()
    {
        System.out.print("Исходный массив: ");
        for(int value : massive)
        {
            System.out.print(value + " ");
        }
        System.out.println();
    }

    public void findDuplicates()
    {
        System.out.print("Повторяющиеся элементы: ");
        List<Integer> duplicates = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : map.entrySet())
        {
            if (entry.getValue() > 1)
            {
                duplicates.add(entry.getKey());
            }
        }
        System.out.println(duplicates);
    }

    public void printUniqueMassive()
    {
        int[] uniqueMassive = new int[map.size()];
        int i = 0;
        for (Integer key : map.keySet())
        {
            uniqueMassive[i++] = key;
        }
        System.out.println("Массив с уникальными элементами: " + Arrays.toString(uniqueMassive));
    }

    public void printMostFrequent()
    {
        if (map.isEmpty()) return;

        int maxCount = -1;
        int mostFrequentElement = massive[0];

        for (Map.Entry<Integer, Integer> entry : map.entrySet())
        {
            if (entry.getValue() > maxCount)
            {
                maxCount = entry.getValue();
                mostFrequentElement = entry.getKey();
            }
        }
        System.out.println("Самый частый элемент: " + mostFrequentElement + " (встречается " + maxCount + " раз)");
    }
}