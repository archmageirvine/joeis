package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278725 Number of n X 6 0..3 arrays with rows in nondecreasing lexicographic order and columns in nonincreasing lexicographic order.
 * @author Gregory Morse
 */
public class A278725 extends ArraySelector {

  /** Construct the sequence. */
  public A278725() {
    super(1, new LexicographicMistakeArray(4, 0, true), 1, n -> new int[] {n, 6});
  }
}
