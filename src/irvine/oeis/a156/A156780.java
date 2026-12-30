package irvine.oeis.a156;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A156780 sp(n)*pi(n) = A034387(n)*A000720(n) = (sum of primes &lt;= n)*(number of primes &lt;= n).
 * @author Gregory Morse
 */
public class A156780 extends Sequence0 {

  private Z mN = Z.NEG_ONE;
  private Z mSum = Z.ZERO;
  private long mCount = 0;

  @Override
  public Z next() {
    mN = mN.add(1);
    if (mN.isProbablePrime()) {
      mSum = mSum.add(mN);
      ++mCount;
    }
    return mSum.multiply(mCount);
  }
}
