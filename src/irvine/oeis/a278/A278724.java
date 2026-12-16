package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278724 Number of nX5 0..3 arrays with rows in nondecreasing lexicographic order and columns in nonincreasing lexicographic order.
 * @author Gregory Morse
 */
public class A278724 extends ArraySelector {

  /** Construct the sequence. */
  public A278724() {
    super(1, new LexicographicMistakeArray(4, 0, true), 1, n -> new int[] {n, 5});
  }
}
