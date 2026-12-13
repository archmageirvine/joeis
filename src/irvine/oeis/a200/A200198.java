package irvine.oeis.a200;

import irvine.oeis.NonzeroDifferenceWords;
import irvine.oeis.NonzeroDifferenceWords.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A200198 Number of -2..2 arrays x(0..n+2) of n+3 elements with zero sum and nonzero second and third differences.
 * @author Gregory Morse
 */
public class A200198 extends ArraySelector {

  /** Construct the sequence. */
  public A200198() {
    super(1, new NonzeroDifferenceWords(Rule.SECOND_THIRD), 1, n -> new int[] {n, 2});
  }
}
