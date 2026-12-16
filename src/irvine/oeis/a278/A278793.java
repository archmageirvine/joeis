package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278793 Number of nX2 0..3 arrays with rows in nondecreasing lexicographic order and columns in nonincreasing lexicographic order, but with exactly two mistakes.
 * @author Gregory Morse
 */
public class A278793 extends ArraySelector {

  /** Construct the sequence. */
  public A278793() {
    super(1, new LexicographicMistakeArray(4, 2, true), 1, n -> new int[] {n, 2});
  }
}
