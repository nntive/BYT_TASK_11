package ex1;

public class Matcher {

	public boolean match(int[] expected, int[] actual, int clipLimit, int delta) {
		if (expected.length != actual.length) {
			return false;
		}

		int[] clippedActual = clipValues(actual, clipLimit);
		return withinDelta(expected, clippedActual, delta);
	}

	private int[] clipValues(int[] values, int clipLimit) {
		int[] clipped = new int[values.length];
		for (int i = 0; i < values.length; i++) {
			clipped[i] = Math.min(values[i], clipLimit);
		}
		return clipped;
	}

	private boolean withinDelta(int[] expected, int[] actual, int delta) {
		for (int i = 0; i < actual.length; i++) {
			if (Math.abs(expected[i] - actual[i]) > delta) {
				return false;
			}
		}
		return true;
	}
}