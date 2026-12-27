package irvine.oeis.a400;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A400447 Maximum difference between successive terms in the subsequence of integers which are divisible by exactly one of the first n primes.
 * @author Sean A. Irvine
 */
public class A400447 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private Z mPrimorial = Z.ONE;
  private long mP = 1;

  @Override
  public Z next() {
    mP = mPrime.nextPrime(mP);
    mPrimorial = mPrimorial.multiply(mP);

    Z first = null;
    Z last = null;
    Z maxGap = Z.ZERO;

    // Find all integers divisible by exactly one of the primes.
    for (Z k = Z.ONE; k.compareTo(mPrimorial) <= 0; k = k.add(1)) {
      int count = 0;

      for (long q = 2; q <= mP; q = mPrime.nextPrime(q)) {
        if (k.mod(q) == 0 && ++count > 1) {
          break;
        }
      }
      if (count == 1) {
        if (first == null) {
          first = k;
        } else {
          final Z gap = k.subtract(last);
          if (gap.compareTo(maxGap) > 0) {
            maxGap = gap;
          }
        }
        last = k;
      }
    }
    // Include the circular gap from the last position to the first
    final Z circularGap = mPrimorial.subtract(last).add(first);
    return maxGap.max(circularGap);
  }
}
