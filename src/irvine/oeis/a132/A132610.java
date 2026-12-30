package irvine.oeis.a132;

import irvine.math.z.Z;
import irvine.oeis.a101.A101479;

/**
 * A132610 Triangle T, read by rows, where row n+1 of T = row n of matrix power T^(2n) with appended '1' for n&gt;=0 with T(0,0)=1.
 * @author Gregory Morse
 */
public class A132610 extends A101479 {

  @Override
  protected Z exponent(final int n) {
    return Z.valueOf(2L * n);
  }
}
