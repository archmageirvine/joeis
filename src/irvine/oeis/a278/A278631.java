package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278631 Number of nX5 0..2 arrays with rows in nondecreasing lexicographic order and columns in nonincreasing lexicographic order, but with exactly two mistakes.
 * @author Gregory Morse
 */
public class A278631 extends ArraySelector {

  /** Construct the sequence. */
  public A278631() {
    super(1, new LexicographicMistakeArray(3, 2, true), 1, n -> new int[] {n, 5});
  }
}
