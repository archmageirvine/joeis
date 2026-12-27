package irvine.oeis.a242;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;

/**
 * A242177 Numbers k such that k*7^k + 1 is prime.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A242177 extends Sequence1 implements DirectSequence {

  private static final BigInteger SEVEN = BigInteger.valueOf(7);
  private static final int BLOCK = 10000;
  private static final int BOUND = 200000;
  private final BitSet mComposite = new BitSet();
  private final int[] mPowers = new int[BOUND];
  private final List<Z> mTerms = new ArrayList<>();
  private int mN = 0;
  private int mLimit = 0;
  private int mK = 0;

  private void sieve() {
    final int limit = Math.addExact(mLimit, BLOCK);
    final Fast prime = new Fast();
    for (int p = 2; p < BOUND; p = (int) prime.nextPrime(p)) {
      long power = mLimit == 0 ? 1 : mPowers[p];
      for (int k = mLimit + 1; k <= limit; ++k) {
        power = power * 7 % p;
        if (k > 5 && (power * k + 1) % p == 0) {
          mComposite.set(k);
        }
      }
      mPowers[p] = (int) power;
    }
    mLimit = limit;
  }

  private static boolean isPrime(final int k) {
    final BigInteger m = SEVEN.pow(k).multiply(BigInteger.valueOf(k));
    final BigInteger n = m.add(BigInteger.ONE);
    if (k <= 5) {
      return Z.valueOf(n.longValueExact()).isPrime();
    }
    // Pocklington: the known prime-power factor 7^k of n-1 exceeds sqrt(n).
    final BigInteger e = m.divide(SEVEN);
    for (BigInteger a = BigInteger.TWO; ; a = a.add(BigInteger.ONE)) {
      final BigInteger b = a.modPow(e, n);
      if (!b.modPow(SEVEN, n).equals(BigInteger.ONE)) {
        return false;
      }
      if (!b.equals(BigInteger.ONE)) {
        return b.subtract(BigInteger.ONE).gcd(n).equals(BigInteger.ONE);
      }
    }
  }

  private Z search(final long n, final boolean useCache) {
    if (n < 1) {
      throw new UnsupportedOperationException();
    }
    while (mTerms.size() < n) {
      if (useCache && mTerms.size() == 2) {
        // The full search for the third term took about 18 minutes.
        mK = 9898;
      } else {
        do {
          while (mComposite.nextClearBit(mK + 1) > mLimit) {
            sieve();
          }
          mK = mComposite.nextClearBit(mK + 1);
        } while (!isPrime(mK));
      }
      mTerms.add(Z.valueOf(mK));
    }
    return mTerms.get(Math.toIntExact(n - 1));
  }

  /**
   * Search without the cached third term.
   * @param n one-based index
   * @return the index of the requested generalized Cullen prime
   */
  public static Z compute(final long n) {
    return new A242177().search(n, false);
  }

  @Override
  public Z a(final long n) {
    return search(n, true);
  }

  @Override
  public Z a(final Z n) {
    return a(n.longValueExact());
  }

  @Override
  public Z next() {
    return a(++mN);
  }
}
