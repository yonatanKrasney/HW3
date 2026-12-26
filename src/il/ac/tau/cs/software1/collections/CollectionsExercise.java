package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) // Question 14
	{
		Map<Character, Map<String, Integer>> counts = new HashMap<>();
		Map<Character, Integer> result = new HashMap<>();

		for (Map<Character, Set<String>> dict : mapsList)
		{
			for (Character key : dict.keySet())
			{
				if (!counts.containsKey(key))
				{
					counts.put(key, new HashMap<>());
					result.put(key, 0);
				}

				Map<String, Integer> wordCounts = counts.get(key);
				for (String word : dict.get(key))
				{
					int count = wordCounts.getOrDefault(word, 0) + 1;
					wordCounts.put(word, count);
					result.put(key, Math.max(result.get(key), count));
				}
			}
		}
		return result;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) // Question 15
	{
		List<Integer> sorted = new ArrayList<>(lst);
		Comparator<Integer> comparator = new Comparator<Integer>()
		{
			@Override
			public int compare(Integer a, Integer b)
			{
				return Double.compare(Math.cos(a % p), Math.cos(b % p));
			}
		};

		Collections.sort(sorted, comparator);
		return sorted;
	}
}
