package irvine.oeis.a175;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A175265 a(1)=1. a(n) = the smallest integer &gt; a(n-1) where |d(a(n)) - d(a(n-1))| = 1; d(n) is the number of divisors of n.
 * @author Gregory Morse
 */
public class A175265 extends Sequence1 {

  private long mN;
  private long mTau;

  @Override
  public Z next() {
    while (true) {
      final long tau = Functions.SIGMA0.l(++mN);
      if (Math.abs(tau - mTau) == 1) {
        mTau = tau;
        return Z.valueOf(mN);
      }
    }
  }
}
