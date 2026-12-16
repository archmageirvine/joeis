package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278848 Number of n X n 0..1 arrays with rows in nondecreasing lexicographic order and columns in nonincreasing lexicographic order, but with exactly three mistakes.
 * @author Gregory Morse
 */
public class A278848 extends ArraySelector {

  /** Construct the sequence. */
  public A278848() {
    super(1, new LexicographicMistakeArray(2, 3, true), 1, n -> new int[] {n, n});
  }
}
