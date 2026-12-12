package irvine.oeis.a200;

import irvine.oeis.NonzeroDifferenceWords;
import irvine.oeis.NonzeroDifferenceWords.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A200559
 * @author Gregory Morse
 */
public class A200559 extends ArraySelector {

  /** Construct the sequence. */
  public A200559() {
    super(1, new NonzeroDifferenceWords(Rule.SECOND), 1, n -> new int[] {7, n});
  }
}
