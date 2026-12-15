package irvine.oeis.a188;

import irvine.oeis.SymmetricZeroSumArray;
import irvine.oeis.SymmetricZeroSumArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A188008
 * @author Gregory Morse
 */
public class A188008 extends ArraySelector {

  /** Construct the sequence. */
  public A188008() {
    super(1, new SymmetricZeroSumArray(Rule.SIGNED_SQUARES), 1, n -> new int[] {8, n});
  }
}
