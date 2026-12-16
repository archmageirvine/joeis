package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278895 Number of nX7 0..3 arrays with rows in nondecreasing lexicographic order and columns in nonincreasing lexicographic order, but with exactly three mistakes.
 * @author Gregory Morse
 */
public class A278895 extends ArraySelector {

  /** Construct the sequence. */
  public A278895() {
    super(1, new LexicographicMistakeArray(4, 3, true), 1, n -> new int[] {n, 7});
  }
}
