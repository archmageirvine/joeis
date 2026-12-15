package irvine.oeis.a188;

import irvine.oeis.SymmetricZeroSumArray;
import irvine.oeis.SymmetricZeroSumArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A188114
 * @author Gregory Morse
 */
public class A188114 extends ArraySelector {

  /** Construct the sequence. */
  public A188114() {
    super(1, new SymmetricZeroSumArray(Rule.NONZERO_DISTINCT), 1, n -> new int[] {n, 1});
  }
}
