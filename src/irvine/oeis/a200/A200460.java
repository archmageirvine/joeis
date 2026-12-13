package irvine.oeis.a200;

import irvine.oeis.NonzeroDifferenceWords;
import irvine.oeis.NonzeroDifferenceWords.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A200460 Number of -n..n arrays x(0..7) of 8 elements with zero sum and nonzero first and second differences.
 * @author Gregory Morse
 */
public class A200460 extends ArraySelector {

  /** Construct the sequence. */
  public A200460() {
    super(1, new NonzeroDifferenceWords(Rule.FIRST_SECOND), 1, n -> new int[] {6, n});
  }
}
