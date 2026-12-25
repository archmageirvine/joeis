package irvine.oeis.a269;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A269364 Difference between the number of occurrences of prime gaps not divisible by 3, versus number of prime gaps that are multiples of 3, up to n-th prime gap: a(n) = A269849(n) - A269850(n).
 * @author Gregory Morse
 */
public class A269364 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private Z mP = Z.TWO;
  private Z mTotal = Z.ZERO;

  @Override
  public Z next() {
    final Z q = mPrime.nextPrime(mP);
    mTotal = mTotal.add(q.subtract(mP).mod(3) == 0 ? -1 : 1);
    mP = q;
    return mTotal;
  }
}
