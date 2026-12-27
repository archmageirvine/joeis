package irvine.oeis.a321;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000040;
import irvine.oeis.a007.A007504;

/**
 * A321578 a(n) is the maximum value of k such that A007504(k) &lt;= prime(n).
 * @author Gregory Morse
 */
public class A321578 extends Sequence1 {

  private final A000040 mPrimes = new A000040();
  private final A007504 mSums = new A007504();
  private Z mSum = mSums.next();
  private long mK = -1;

  @Override
  public Z next() {
    final Z p = mPrimes.next();
    while (mSum.compareTo(p) <= 0) {
      ++mK;
      mSum = mSums.next();
    }
    return Z.valueOf(mK);
  }
}
