package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278626 Number of nX7 0..2 arrays with rows in nondecreasing lexicographic order and columns in nonincreasing lexicographic order, but with exactly one mistake.
 * @author Gregory Morse
 */
public class A278626 extends ArraySelector {

  /** Construct the sequence. */
  public A278626() {
    super(1, new LexicographicMistakeArray(3, 1, true), 1, n -> new int[] {n, 7});
  }
}
