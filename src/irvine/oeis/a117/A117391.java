package irvine.oeis.a117;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A117391 a(n) = Max{gcd(i,j): prime(n) &lt; i &lt; prime(n+1) &lt; j &lt; prime(n+2)}.
 * @author Gregory Morse
 */
public class A117391 extends AbstractSequence {

  /** Construct the sequence. */
  public A117391() {
    super(2);
  }

  private final Fast mPrime = new Fast();
  private long mP = 3;

  @Override
  public Z next() {
    final long p = mP;
    mP = mPrime.nextPrime(mP);
    final long r = mPrime.nextPrime(mP);
    long max = 0;
    for (long i = p + 1; i < mP; ++i) {
      for (long j = mP + 1; j < r; ++j) {
        max = Math.max(max, Functions.GCD.l(i, j));
      }
    }
    return Z.valueOf(max);
  }
}
