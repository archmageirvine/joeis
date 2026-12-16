package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278630 Number of nX4 0..2 arrays with rows in nondecreasing lexicographic order and columns in nonincreasing lexicographic order, but with exactly two mistakes.
 * @author Gregory Morse
 */
public class A278630 extends ArraySelector {

  /** Construct the sequence. */
  public A278630() {
    super(1, new LexicographicMistakeArray(3, 2, true), 1, n -> new int[] {n, 4});
  }
}
