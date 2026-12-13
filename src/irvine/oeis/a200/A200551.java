package irvine.oeis.a200;

import irvine.oeis.NonzeroDifferenceWords;
import irvine.oeis.NonzeroDifferenceWords.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A200551 Number of -6..6 arrays x(0..n+1) of n+2 elements with zero sum and nonzero second differences.
 * @author Gregory Morse
 */
public class A200551 extends ArraySelector {

  /** Construct the sequence. */
  public A200551() {
    super(1, new NonzeroDifferenceWords(Rule.SECOND), 1, n -> new int[] {n, 6});
  }
}
