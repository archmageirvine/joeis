package irvine.oeis.a124;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A124224 Table T(n,k) = reciprocal of k-th number prime to n, modulo n, for 1 &lt;= k &lt;= phi(n).
 * @author Gregory Morse
 */
public class A124224 extends Sequence1 {

  private Z mN = Z.ONE;
  private Z mK = Z.ZERO;

  @Override
  public Z next() {
    do {
      if (mK.equals(mN)) {
        mN = mN.add(1);
        mK = Z.ZERO;
      }
      mK = mK.add(1);
    } while (!mK.gcd(mN).isOne());
    return mN.isOne() ? Z.ZERO : mK.modInverse(mN);
  }
}
