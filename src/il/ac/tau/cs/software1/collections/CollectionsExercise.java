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
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Map<String, Integer>> frequencies = new HashMap<>();
		for (Map<Character, Set<String>> d : mapsList) {
			for (Character c : d.keySet()) {
				if (!frequencies.containsKey(c)) {
					frequencies.put(c, new HashMap<>());
				}
				Map<String, Integer> counts = frequencies.get(c);
				for (String s : d.get(c)) {
					if (!counts.containsKey(s)) {
						counts.put(s, 1);
					} else {
						counts.put(s, counts.get(s) + 1);
					}
				}
			}
		}
		Map<Character, Integer> result = new HashMap<>();
		for (Character c : frequencies.keySet()) {
			int max = 0;
			for (int count : frequencies.get(c).values()) {
				if (count > max) {
					max = count;
				}
			}
			result.put(c, max);
		}
		return result;
	}
		
	

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> copy = new ArrayList<>(lst);
		Collections.sort(copy, new Comparator<Integer>() {
			@Override
			public int compare(Integer a, Integer b) {
				return Double.compare(Math.cos(a % p), Math.cos(b % p));
			}
		});
		return copy;
	}
}
