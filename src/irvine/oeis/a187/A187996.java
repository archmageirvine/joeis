package irvine.oeis.a187;

import irvine.oeis.SymmetricZeroSumArray;
import irvine.oeis.SymmetricZeroSumArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A187996 Number of nondecreasing arrangements of n numbers x(i) in -(n+1)..(n+1) with the sum of sign(x(i))*x(i)^2 zero.
 * @author Gregory Morse
 */
public class A187996 extends ArraySelector {

  /** Construct the sequence. */
  public A187996() {
    super(1, new SymmetricZeroSumArray(Rule.SIGNED_SQUARES), 1, n -> new int[] {n, 3});
  }
}
