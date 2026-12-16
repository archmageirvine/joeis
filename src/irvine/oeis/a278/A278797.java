package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278797 Number of nX6 0..3 arrays with rows in nondecreasing lexicographic order and columns in nonincreasing lexicographic order, but with exactly two mistakes.
 * @author Gregory Morse
 */
public class A278797 extends ArraySelector {

  /** Construct the sequence. */
  public A278797() {
    super(1, new LexicographicMistakeArray(4, 2, true), 1, n -> new int[] {n, 6});
  }
}
