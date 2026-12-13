package irvine.oeis.a200;

import irvine.oeis.NonzeroDifferenceWords;
import irvine.oeis.NonzeroDifferenceWords.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A200559 Number of -n..n arrays x(0..8) of 9 elements with zero sum and nonzero second differences.
 * @author Gregory Morse
 */
public class A200559 extends ArraySelector {

  /** Construct the sequence. */
  public A200559() {
    super(1, new NonzeroDifferenceWords(Rule.SECOND), 1, n -> new int[] {7, n});
  }
}
