package irvine.oeis.a188;

import irvine.oeis.SymmetricZeroSumArray;
import irvine.oeis.SymmetricZeroSumArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A188117
 * @author Gregory Morse
 */
public class A188117 extends ArraySelector {

  /** Construct the sequence. */
  public A188117() {
    super(1, new SymmetricZeroSumArray(Rule.NONZERO_DISTINCT), 1, n -> new int[] {n, 4});
  }
}
