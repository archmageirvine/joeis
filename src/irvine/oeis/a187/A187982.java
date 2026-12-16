package irvine.oeis.a187;

import irvine.oeis.SignedPowerMultisets;
import irvine.oeis.triangle.ArraySelector;

/**
 * A187982 Number of nondecreasing arrangements of n numbers x(i) in -(n+1)..(n+1) with the sum of sign(x(i))*2^|x(i)| zero.
 * @author Gregory Morse
 */
public class A187982 extends ArraySelector {

  /** Construct the sequence. */
  public A187982() {
    super(1, new SignedPowerMultisets(), 1, n -> new int[] {n, 3});
  }
}
