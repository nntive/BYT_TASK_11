package ex4;

public class Person {
	public String last;
	public String first;
	public String middle;

	public Person(String last, String first, String middle) {
		this.last = last;
		this.first = first;
		this.middle = middle;
	}

	public String formatFirstLast() {
		if (hasMiddleName()) {
			return first + " " + middle + " " + last;
		}
		return first + " " + last;
	}

	public String formatLastFirst() {
		if (hasMiddleName()) {
			return last + ", " + first + " " + middle;
		}
		return last + ", " + first;
	}

	private boolean hasMiddleName() {
		return middle != null;
	}

	@Override
	public String toString() {
		return formatLastFirst();
	}
}