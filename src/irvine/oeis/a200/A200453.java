package irvine.oeis.a200;

import irvine.oeis.NonzeroDifferenceWords;
import irvine.oeis.NonzeroDifferenceWords.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A200453 Number of -7..7 arrays x(0..n+1) of n+2 elements with zero sum and nonzero first and second differences.
 * @author Gregory Morse
 */
public class A200453 extends ArraySelector {

  /** Construct the sequence. */
  public A200453() {
    super(1, new NonzeroDifferenceWords(Rule.FIRST_SECOND), 1, n -> new int[] {n, 7});
  }
}
