package irvine.oeis.a200;

import irvine.oeis.NonzeroDifferenceWords;
import irvine.oeis.NonzeroDifferenceWords.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A200449 Number of -3..3 arrays x(0..n+1) of n+2 elements with zero sum and nonzero first and second differences.
 * @author Gregory Morse
 */
public class A200449 extends ArraySelector {

  /** Construct the sequence. */
  public A200449() {
    super(1, new NonzeroDifferenceWords(Rule.FIRST_SECOND), 1, n -> new int[] {n, 3});
  }
}
