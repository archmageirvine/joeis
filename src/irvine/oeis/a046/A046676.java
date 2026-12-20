package irvine.oeis.a046;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a008.A008284;

/**
 * A046676 Expansion of 1 + Sum_{k&gt;=1} x^(p_1+p_2+...+p_k)/((1-x)*(1-x^2)*(1-x^3)*...*(1-x^k)) (where p_i are the primes).
 * @author Sean A. Irvine
 */
public class A046676 extends Sequence0 {

  private final A008284 mPartitions = new A008284();
  private final Fast mPrime = new Fast();
  private long mN = -1;

  @Override
  public Z next() {
    Z sum = Z.ZERO;
    long remaining = ++mN;
    long p = 2;
    for (long k = 1; p <= remaining; ++k, p = mPrime.nextPrime(p)) {
      remaining -= p;
      // Partitions into at most k parts, padded to k positive parts.
      sum = sum.add(mPartitions.get(remaining + k, k));
    }
    return mN == 0 ? Z.ONE : sum;
  }
}
