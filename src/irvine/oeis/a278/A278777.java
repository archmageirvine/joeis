package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278777 Number of nX7 0..1 arrays with rows in nondecreasing lexicographic order and columns in nonincreasing lexicographic order, but with exactly two mistakes.
 * @author Gregory Morse
 */
public class A278777 extends ArraySelector {

  /** Construct the sequence. */
  public A278777() {
    super(1, new LexicographicMistakeArray(2, 2, true), 1, n -> new int[] {n, 7});
  }
}
