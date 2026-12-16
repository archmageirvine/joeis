package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278795 Number of n X 4 0..3 arrays with rows in nondecreasing lexicographic order and columns in nonincreasing lexicographic order, but with exactly two mistakes.
 * @author Gregory Morse
 */
public class A278795 extends ArraySelector {

  /** Construct the sequence. */
  public A278795() {
    super(1, new LexicographicMistakeArray(4, 2, true), 1, n -> new int[] {n, 4});
  }
}
