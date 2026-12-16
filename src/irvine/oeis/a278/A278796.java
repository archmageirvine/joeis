package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278796 Number of nX5 0..3 arrays with rows in nondecreasing lexicographic order and columns in nonincreasing lexicographic order, but with exactly two mistakes.
 * @author Gregory Morse
 */
public class A278796 extends ArraySelector {

  /** Construct the sequence. */
  public A278796() {
    super(1, new LexicographicMistakeArray(4, 2, true), 1, n -> new int[] {n, 5});
  }
}
