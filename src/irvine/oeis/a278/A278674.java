package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278674 Number of nX6 0..1 arrays with rows in nondecreasing lexicographic order and columns in nonincreasing lexicographic order, but with exactly one mistake.
 * @author Gregory Morse
 */
public class A278674 extends ArraySelector {

  /** Construct the sequence. */
  public A278674() {
    super(1, new LexicographicMistakeArray(2, 1, true), 1, n -> new int[] {n, 6});
  }
}
