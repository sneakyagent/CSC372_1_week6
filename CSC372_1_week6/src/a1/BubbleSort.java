package a1;

import java.util.Comparator;
import java.util.List;

public final class BubbleSort {

	public static <T> void bubbleSort(List<T> list, Comparator<? super T> cmp) {
		int n = list.size();
		boolean swapped;

		for (int i = 0; i < n - 1; i++) {
			swapped = false;
			for (int j = 0; j < n - i - 1; j++) {
				if (cmp.compare(list.get(j), list.get(j + 1)) > 0) {
					swap(list, j, j + 1);
					swapped = true;
				}
			}
			if (!swapped) {
				break;
			}
		}
	}

	private static <T> void swap(List<T> list, int i, int j) {
		T temp = list.get(i);
		list.set(i, list.get(j));
		list.set(j, temp);
	}
}
