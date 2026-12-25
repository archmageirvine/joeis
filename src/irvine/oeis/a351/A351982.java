package irvine.oeis.a351;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import java.util.Arrays;

/**
 * A351982 Number of integer partitions of n into prime parts with prime multiplicities.
 * @author Gregory Morse
 */
public class A351982 extends Sequence0 {
  private final Fast mPrime = new Fast();
  private Z[] mCounts = {Z.ONE};
  private int mN = -1;

  @Override
  public Z next() {
    if (++mN >= mCounts.length) {
      final int limit = Math.multiplyExact(mCounts.length, 2);
      Z[] series = new Z[limit + 1];
      Arrays.fill(series, Z.ZERO);
      series[0] = Z.ONE;
      for (long p = 2; 2 * p <= limit; p = mPrime.nextPrime(p)) {
        final Z[] next = series.clone();
        // For each distinct prime part p use none, or use p exactly q times
        // for one prime q. Read every nonconstant contribution from series.
        for (long q = 2; p * q <= limit; q = mPrime.nextPrime(q)) {
          final int shift = (int) (p * q);
          for (int j = shift; j <= limit; ++j) {
            next[j] = next[j].add(series[j - shift]);
          }
        }
        series = next;
      }
      mCounts = series;
    }
    return mCounts[mN];
  }
}
