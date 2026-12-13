package irvine.oeis.a200;

import irvine.oeis.NonzeroDifferenceWords;
import irvine.oeis.NonzeroDifferenceWords.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A200199 Number of -3..3 arrays x(0..n+2) of n+3 elements with zero sum and nonzero second and third differences.
 * @author Gregory Morse
 */
public class A200199 extends ArraySelector {

  /** Construct the sequence. */
  public A200199() {
    super(1, new NonzeroDifferenceWords(Rule.SECOND_THIRD), 1, n -> new int[] {n, 3});
  }
}
