package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278624 Number of nX5 0..2 arrays with rows in nondecreasing lexicographic order and columns in nonincreasing lexicographic order, but with exactly one mistake.
 * @author Gregory Morse
 */
public class A278624 extends ArraySelector {

  /** Construct the sequence. */
  public A278624() {
    super(1, new LexicographicMistakeArray(3, 1, true), 1, n -> new int[] {n, 5});
  }
}
