package irvine.oeis.a187;

import irvine.oeis.SignedPowerMultisets;
import irvine.oeis.triangle.ArraySelector;

/**
 * A187979 Number of nondecreasing arrangements of n numbers x(i) in -(2n-2)..(2n-2) with the sum of sign(x(i))*2^|x(i)| zero.
 * @author Gregory Morse
 */
public class A187979 extends ArraySelector {

  /** Construct the sequence. */
  public A187979() {
    super(1, new SignedPowerMultisets(), 1, n -> new int[] {n, n});
  }
}
