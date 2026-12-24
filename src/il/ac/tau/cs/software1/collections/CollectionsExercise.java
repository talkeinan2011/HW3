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
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) {
		Map<Character, Map<String, Integer>> counts = new HashMap<>();
		Map<Character, Integer> result = new HashMap<>();

		for (Map<Character, Set<String>> dict : mapsList) {
			for (Character ch : dict.keySet()) {
				if (counts.containsKey(ch) == false) {
					counts.put(ch, new HashMap<>());
					result.put(ch, 0);
				}

				Map<String, Integer> stringCounts = counts.get(ch);

				for (String str : dict.get(ch)) {
					int count = stringCounts.getOrDefault(str, 0) + 1; //getOrDefault returns the value of the key if it exists, otherwise it returns 0
					stringCounts.put(str, count);
					result.put(ch, Math.max(result.get(ch), count));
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
	public static List<Integer> weirdSort(List<Integer> lst, int p) {
		List<Integer> result = new ArrayList<>(lst);
		Collections.sort(result, WeirdSortHelper(p));
		return result;
	}

	private static Comparator<Integer> WeirdSortHelper(int p) {
		return new Comparator<Integer>() {
			@Override
			public int compare(Integer a, Integer b) {
				return Double.compare(Math.cos(a % p), Math.cos(b % p));
			}
		};
	}
}
