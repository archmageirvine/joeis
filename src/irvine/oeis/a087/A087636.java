package irvine.oeis.a087;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;

/**
 * A087636 Number of n-digit lunar primes.
 * @author Sean A. Irvine
 */
public class A087636 extends Sequence1 {

  private final Sequence mLunarPrimes = new A087097();
  private Z mP = mLunarPrimes.next();
  private Z mLim = Z.ONE;

  @Override
  public Z next() {
    long count = 0;
    mLim = mLim.multiply(10);
    while (mP.compareTo(mLim) < 0) {
      ++count;
      mP = mLunarPrimes.next();
    }
    return Z.valueOf(count);
  }
}

