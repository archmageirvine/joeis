package irvine.oeis.a200;

import irvine.oeis.NonzeroDifferenceWords;
import irvine.oeis.NonzeroDifferenceWords.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A200549
 * @author Gregory Morse
 */
public class A200549 extends ArraySelector {

  /** Construct the sequence. */
  public A200549() {
    super(1, new NonzeroDifferenceWords(Rule.SECOND), 1, n -> new int[] {n, 4});
  }
}
