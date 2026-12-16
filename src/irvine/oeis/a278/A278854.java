package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278854 Number of nX7 0..1 arrays with rows in nondecreasing lexicographic order and columns in nonincreasing lexicographic order, but with exactly three mistakes.
 * @author Gregory Morse
 */
public class A278854 extends ArraySelector {

  /** Construct the sequence. */
  public A278854() {
    super(1, new LexicographicMistakeArray(2, 3, true), 1, n -> new int[] {n, 7});
  }
}
