package irvine.oeis.a384;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A384047 Triangle read by rows: T(n, k) for 1 &lt;= k &lt;= n is the largest divisor of k that is a unitary divisor of n.
 * @author Gregory Morse
 */
public class A384047 extends Sequence1 {

  private long mN = 0;
  private long mK = 0;
  private Z[] mPowers;

  @Override
  public Z next() {
    if (++mK > mN) {
      mK = 1;
      mPowers = Jaguar.factor(++mN).makeUnitary().toZArray();
    }
    Z prod = Z.ONE;
    for (final Z q : mPowers) {
      if (mK % q.longValue() == 0) {
        prod = prod.multiply(q);
      }
    }
    return prod;
  }
}
