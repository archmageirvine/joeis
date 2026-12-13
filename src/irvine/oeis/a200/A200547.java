package irvine.oeis.a200;

import irvine.oeis.NonzeroDifferenceWords;
import irvine.oeis.NonzeroDifferenceWords.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A200547
 * @author Gregory Morse
 */
public class A200547 extends ArraySelector {

  /** Construct the sequence. */
  public A200547() {
    super(1, new NonzeroDifferenceWords(Rule.SECOND), 1, n -> new int[] {n, 2});
  }
}
