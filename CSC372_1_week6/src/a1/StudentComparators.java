package a1;

import java.util.Comparator;

public class StudentComparators {

	public static class ByName implements Comparator<Student> {
		@Override
		public int compare(Student a, Student b) {
			int ci = a.getName().compareToIgnoreCase(b.getName());
			if (ci != 0) {
				return ci;
			}
			return Integer.compare(a.getRollno(), b.getRollno());
		}
	}

	public static class ByRollno implements Comparator<Student> {
		@Override
		public int compare(Student a, Student b) {
			return Integer.compare(a.getRollno(), b.getRollno());
		}
	}
}
