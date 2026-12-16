package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278723 Number of nX4 0..3 arrays with rows in nondecreasing lexicographic order and columns in nonincreasing lexicographic order.
 * @author Gregory Morse
 */
public class A278723 extends ArraySelector {

  /** Construct the sequence. */
  public A278723() {
    super(1, new LexicographicMistakeArray(4, 0, true), 1, n -> new int[] {n, 4});
  }
}
