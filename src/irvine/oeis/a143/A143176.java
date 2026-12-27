package irvine.oeis.a143;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A143176 a(1)=1. a(n) is the smallest positive multiple of n that has more divisors than a(n-1) has.
 * @author Gregory Morse
 */
public class A143176 extends Sequence1 {

  private final int mIncrement;
  private long mN;
  private Z mBest = Z.ONE;
  private FactorSequence mFactors;
  private Z[] mPrimes;

  protected A143176(final int increment) {
    mIncrement = increment;
  }

  /** Construct the sequence. */
  public A143176() {
    this(1);
  }

  // First assign exponents to primes dividing n. For all other primes, a
  // minimum uses consecutive available primes with nonincreasing exponents.
  private void search(final Z m, final Z count, final Z target, final int index, final long prime, final int limit) {
    if (m.compareTo(mBest) >= 0) {
      return;
    }
    if (count.compareTo(target) >= 0) {
      mBest = m;
      return;
    }
    if (index < mPrimes.length) {
      final Z p = mPrimes[index];
      final int d = mFactors.getExponent(p) + 1;
      final Z rest = count.divide(d);
      int e = d;
      for (Z v = m; v.compareTo(mBest) < 0; v = v.multiply(p)) {
        search(v, rest.multiply(e++), target, index + 1, prime, limit);
      }
    } else {
      long p = prime;
      do {
        p = Functions.NEXT_PRIME.l(p);
      } while (mN % p == 0);
      Z v = m;
      for (int e = 1; e <= limit; ++e) {
        v = v.multiply(p);
        if (v.compareTo(mBest) >= 0) {
          break;
        }
        search(v, count.multiply(e + 1), target, index, p, e);
      }
    }
  }

  @Override
  public Z next() {
    if (++mN > 1) {
      final Z target = Functions.SIGMA0.z(mBest).add(mIncrement);
      // Twice the lcm is a multiple of n with strictly more divisors.
      final Z n = Z.valueOf(mN);
      mBest = mBest.divide(mBest.gcd(n)).multiply(n).multiply2();
      mFactors = Jaguar.factor(n);
      mPrimes = mFactors.toZArray();
      search(n, mFactors.sigma0(), target, 0, 1, mBest.bitLength());
    }
    return mBest;
  }
}
