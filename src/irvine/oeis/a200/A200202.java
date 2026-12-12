package irvine.oeis.a200;

import irvine.oeis.NonzeroDifferenceWords;
import irvine.oeis.NonzeroDifferenceWords.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A200202
 * @author Gregory Morse
 */
public class A200202 extends ArraySelector {

  /** Construct the sequence. */
  public A200202() {
    super(1, new NonzeroDifferenceWords(Rule.SECOND_THIRD), 1, n -> new int[] {n, 6});
  }
}
