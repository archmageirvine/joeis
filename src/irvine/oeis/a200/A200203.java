package irvine.oeis.a200;

import irvine.oeis.NonzeroDifferenceWords;
import irvine.oeis.NonzeroDifferenceWords.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A200203 Number of -7..7 arrays x(0..n+2) of n+3 elements with zero sum and nonzero second and third differences.
 * @author Gregory Morse
 */
public class A200203 extends ArraySelector {

  /** Construct the sequence. */
  public A200203() {
    super(1, new NonzeroDifferenceWords(Rule.SECOND_THIRD), 1, n -> new int[] {n, 7});
  }
}
