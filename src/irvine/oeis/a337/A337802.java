package irvine.oeis.a337;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A337802 Minimum value of the cyclic self-convolution of the first n terms of the characteristic function of primes.
 * @author Gregory Morse
 */
public class A337802 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private int mN;

  @Override
  public Z next() {
    final int[] counts = new int[++mN];
    for (long p = 2; p <= mN; p = mPrime.nextPrime(p)) {
      for (long q = p; q <= mN; q = mPrime.nextPrime(q)) {
        counts[(int) ((p + q) % mN)] += p == q ? 1 : 2;
      }
    }
    int min = mN;
    for (final int count : counts) {
      min = Math.min(min, count);
    }
    return Z.valueOf(min);
  }

}
