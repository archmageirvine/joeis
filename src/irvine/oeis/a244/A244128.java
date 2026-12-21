package irvine.oeis.a244;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A244128 Triangle read by rows: coefficients T(n,k) of a binomial decomposition of 0^(n-1) as Sum(k=0..n)T(n,k)*binomial(n,k).
 * @author Gregory Morse
 */
public class A244128 extends Sequence1 {

  private int mN = 0;
  private int mK = 0;

  @Override
  public Z next() {
    if (++mK > mN) {
      ++mN;
      mK = 0;
      return Z.ZERO;
    }
    final Z t = Z.valueOf(mK).pow(mN - 1);
    return (mK & 1) == 0 ? t.negate() : t;
  }
}
