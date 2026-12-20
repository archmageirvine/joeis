package irvine.oeis.a054;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A054375 Table of resultants for Chebyshev polynomials T_k(x) and T_n(x).
 * @author Sean A. Irvine
 */
public class A054375 extends Sequence1 {

  private int mN = 0;
  private int mM = 0;

  @Override
  public Z next() {
    if (++mM > mN) {
      ++mN;
      mM = 1;
    }
    // The roots cos((2k+1)pi/(2n)) give a common zero iff n/g and m/g are odd.
    final int g = Functions.GCD.i(mN, mM);
    if (((mN / g) & (mM / g) & 1) != 0) {
      return Z.ZERO;
    }
    final long product = (long) mN * mM;
    return ((product & 2) == 0 ? Z.ONE : Z.NEG_ONE).shiftLeft(product - mN - mM + g);
  }
}
