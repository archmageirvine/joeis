package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278669 Number of n X n 0..1 arrays with rows in nondecreasing lexicographic order and columns in nonincreasing lexicographic order, but with exactly one mistake.
 * @author Gregory Morse
 */
public class A278669 extends ArraySelector {

  /** Construct the sequence. */
  public A278669() {
    super(1, new LexicographicMistakeArray(2, 1, true), 1, n -> new int[] {n, n});
  }
}
