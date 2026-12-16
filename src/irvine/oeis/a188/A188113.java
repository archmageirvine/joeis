package irvine.oeis.a188;

import irvine.oeis.SymmetricZeroSumArray;
import irvine.oeis.SymmetricZeroSumArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A188113 Number of strictly increasing arrangements of n nonzero numbers in -(2n-2)..(2n-2) with sum zero.
 * @author Gregory Morse
 */
public class A188113 extends ArraySelector {

  /** Construct the sequence. */
  public A188113() {
    super(1, new SymmetricZeroSumArray(Rule.NONZERO_DISTINCT), 1, n -> new int[] {n, n});
  }
}
