package irvine.oeis.a054;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A054376 Table of resultants for Chebyshev polynomials U_k(x) and U_n(x).
 * @author Sean A. Irvine
 */
public class A054376 extends Sequence1 {

  private int mN = 0;
  private int mM = 0;

  @Override
  public Z next() {
    if (++mM > mN) {
      ++mN;
      mM = 1;
    }
    // At cos(k*pi/(n+1)) the product of the sine ratios is zero or +/-1.
    if (Functions.GCD.i(mN + 1, mM + 1) != 1) {
      return Z.ZERO;
    }
    final long product = (long) mN * mM;
    return ((product & 2) == 0 ? Z.ONE : Z.NEG_ONE).shiftLeft(product);
  }
}
