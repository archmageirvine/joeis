package irvine.oeis.a132;

import irvine.math.z.Z;
import irvine.oeis.a101.A101479;

/**
 * A132625 Triangle T, read by rows, where row n+1 of T = row n of T^(2^n) with appended '1' for n&gt;=0 with T(0,0)=1.
 * @author Gregory Morse
 */
public class A132625 extends A101479 {

  @Override
  protected Z exponent(final int n) {
    return Z.ONE.shiftLeft(n);
  }
}
