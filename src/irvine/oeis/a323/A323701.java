package irvine.oeis.a323;

import irvine.factor.prime.SegmentedPrimeIterator;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a007.A007504;

/**
 * A323701 a(n) is the number of primes p such that A007504(n) &lt;= p &lt; A007504(n+1).
 * @author Gregory Morse
 */
public class A323701 extends Sequence1 {

  private final Sequence mSums = new A007504().skip(2);
  private final SegmentedPrimeIterator mPrimes = new SegmentedPrimeIterator();
  private long mP = mPrimes.nextPrime();

  @Override
  public Z next() {
    final long limit = mSums.next().longValueExact();
    long count = 0;
    while (mP < limit) {
      ++count;
      mP = mPrimes.nextPrime();
    }
    return Z.valueOf(count);
  }
}
