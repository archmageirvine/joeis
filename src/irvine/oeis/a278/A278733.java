package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278733 Number of n X 7 0..3 arrays with rows in nondecreasing lexicographic order and columns in nonincreasing lexicographic order, but with exactly one mistake.
 * @author Gregory Morse
 */
public class A278733 extends ArraySelector {

  /** Construct the sequence. */
  public A278733() {
    super(1, new LexicographicMistakeArray(4, 1, true), 1, n -> new int[] {n, 7});
  }
}
