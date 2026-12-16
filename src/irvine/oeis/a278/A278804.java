package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278804 Number of n X 5 0..2 arrays with rows in nondecreasing lexicographic order and columns in nonincreasing lexicographic order.
 * @author Gregory Morse
 */
public class A278804 extends ArraySelector {

  /** Construct the sequence. */
  public A278804() {
    super(1, new LexicographicMistakeArray(3, 0, true), 1, n -> new int[] {n, 5});
  }
}
