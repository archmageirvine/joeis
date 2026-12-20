package irvine.oeis.a379;

import java.util.TreeSet;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A379453 Numbers that decrease when they are replaced by the "Look and Say" description (cf. A045918) of their prime factors, counted with multiplicity.
 * @author Gregory Morse
 */
public class A379453 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private final TreeSet<Long> mA = new TreeSet<>();
  private final int mSteps;
  private long mLimit = 1;

  protected A379453(final int steps) {
    mSteps = steps;
  }

  /** Construct the sequence. */
  public A379453() {
    this(1);
  }

  // Saturate descriptions too large to be a decrease.
  private long append(long prefix, final long value) {
    for (long t = value; t > 0; t /= 10) {
      if (prefix > (mLimit - value) / 10) {
        return mLimit;
      }
      prefix *= 10;
    }
    return prefix + value;
  }

  private long describe(long n) {
    long desc = 0;
    for (long p = 2; p <= n / p; p = mPrime.nextPrime(p)) {
      if (n % p == 0) {
        int e = 0;
        do {
          n /= p;
          ++e;
        } while (n % p == 0);
        desc = append(append(desc, e), p);
      }
    }
    return n == 1 ? desc : append(append(desc, 1), n);
  }

  private boolean decreases(long n, long desc) {
    for (int k = 1; k < mSteps && desc < n; ++k) {
      n = desc;
      desc = describe(n);
    }
    return desc < n;
  }

  private void search(final long n, final long desc, final long prev) {
    final long bound = mLimit / n;
    // A final prime p of exponent 1 gives a description (10*desc+1)*10^digits(p)+p.
    // If this cannot decrease, p must occur at least twice or precede a larger prime.
    final long max = append(desc, 1) >= n ? Functions.SQRT.l(bound) : bound;
    for (long p = mPrime.nextPrime(prev); p <= max; p = mPrime.nextPrime(p)) {
      long t = n;
      for (int e = 1; t <= mLimit / p; ++e) {
        t *= p;
        final long d = append(append(desc, e), p);
        if (d >= mLimit) {
          break;
        }
        if (t > mLimit / 2 && decreases(t, d)) {
          mA.add(t);
        }
        if (t < mLimit / p) {
          search(t, d, p);
        }
      }
    }
  }

  @Override
  public Z next() {
    while (mA.isEmpty()) {
      mLimit = Math.multiplyExact(mLimit, 2);
      search(1, 0, 1);
    }
    return Z.valueOf(mA.pollFirst());
  }
}
