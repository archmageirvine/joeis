package irvine.oeis.a187;

import irvine.oeis.SignedPowerMultisets;
import irvine.oeis.triangle.ArraySelector;

/**
 * A187986 Number of nondecreasing arrangements of n numbers x(i) in -(n+5)..(n+5) with the sum of sign(x(i))*2^|x(i)| zero.
 * @author Gregory Morse
 */
public class A187986 extends ArraySelector {

  /** Construct the sequence. */
  public A187986() {
    super(1, new SignedPowerMultisets(), 1, n -> new int[] {n, 7});
  }
}
