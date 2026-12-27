package irvine.oeis.a134;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A134098 a(n) = 2^[n(n+1) - A000120(n)] * [x^n] (1+x)^(1/2^n) for n&gt;=0, where A000120(n) = number of 1's in binary expansion of n.
 * @author Gregory Morse
 */
public class A134098 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    final Z scale = Z.ONE.shiftLeft(++mN);
    Z prod = Z.ONE;
    for (int k = 1; k < mN; ++k) {
      prod = prod.multiply(Z.ONE.subtract(scale.multiply(k)));
    }
    // Cancel the power of 2 in n!.
    return prod.divide(Functions.FACTORIAL.z(mN).shiftRight(mN - Integer.bitCount(mN)));
  }
}
