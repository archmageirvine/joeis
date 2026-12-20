package irvine.oeis.prime;

import java.util.Arrays;
import java.util.function.IntPredicate;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.Sequence1;

/**
 * Primes p such that the base raised to p-1 is congruent to 1 modulo p^2.
 * @author Gregory Morse
 */
public class WieferichPrimes extends FilterSequence {

  // Compute (base^(p-1) - 1) / p mod p. Store a residue as a + b*p.
  // On squaring and multiplying by m, the two digits before carrying are
  // m*a*a and 2*m*a*b. For p < 2^40 and m <= 64 the quotients are
  // below 2^48. Double precision estimates are within one of the floor.
  // Subtraction modulo 2^64 then recovers the small signed remainder.
  private static long quotient(final long base, final long p) {
    final double inv = 1.0 / p;
    long a = base;
    long b = 0;
    for (long bit = Long.highestOneBit(p - 1) >>> 1; bit != 0; bit >>>= 1) {
      final long m = ((p - 1) & bit) == 0 ? 1 : base;
      final long u = m * a;
      long carry = (long) ((double) u * a * inv);
      long low = u * a - carry * p;
      if (low < 0) {
        low += p;
        --carry;
      } else if (low >= p) {
        low -= p;
        ++carry;
      }
      final long q = (long) ((2.0 * u * b + carry) * inv);
      final long high = 2 * u * b + carry - q * p;
      b = high < 0 ? high + p : high >= p ? high - p : high;
      a = low;
    }
    return b;
  }

  private static final class Candidates extends Sequence1 {
    private final Fast mPrime = new Fast();
    private final boolean[] mComposite = new boolean[1 << 20];
    private final long mNum;
    private final long mDen;
    private final int mMod;
    private final IntPredicate mAccept;
    private long mStart = 0;
    private int mIndex = 0;
    private Z mP;

    private Candidates(final long num, final long den, final int mod, final IntPredicate accept) {
      mNum = num;
      mDen = den;
      mMod = mod;
      mAccept = accept;
    }

    private void sieve() {
      Arrays.fill(mComposite, false);
      final long end = mStart + mComposite.length;
      for (long p = 2; p * p < end; p = mPrime.nextPrime(p)) {
        for (long k = Math.max(p * p, (mStart + p - 1) / p * p); k < end; k += p) {
          mComposite[(int) (k - mStart)] = true;
        }
      }
      mIndex = mStart == 0 ? 2 : 0;
    }

    @Override
    public Z next() {
      while (mStart < 1L << 40) {
        if (mIndex == 0) {
          sieve();
        }
        while (mIndex < mComposite.length) {
          final long p = mStart + mIndex;
          if (!mComposite[mIndex++] && mAccept.test((int) (p % mMod))
            && (p <= 64 || mNum < 1 || mNum > 64 || mDen < 1 || mDen > 64
              || quotient(mNum, p) == (mDen == 1 ? 0 : quotient(mDen, p)))) {
            return Z.valueOf(p);
          }
        }
        mStart += mComposite.length;
        mIndex = 0;
      }
      do {
        mP = mPrime.nextPrime(mP == null ? Z.valueOf(mStart) : mP);
      } while (!mAccept.test((int) mP.mod(mMod)));
      return mP;
    }
  }

  /**
   * Construct the sequence.
   * @param base base
   */
  public WieferichPrimes(final long base) {
    this(base, 1, 1, r -> true);
  }

  /**
   * Filter candidate primes by residue, then compare the two powers modulo p squared.
   * @param num numerator
   * @param den denominator
   * @param mod modulus for the residue test
   * @param accept accepted residues
   */
  protected WieferichPrimes(final long num, final long den, final int mod, final IntPredicate accept) {
    super(1, new Candidates(num, den, mod, accept), p -> {
      final Z e = p.subtract(1);
      final Z square = p.square();
      return Z.valueOf(num).modPow(e, square).equals(den == 1 ? Z.ONE : Z.valueOf(den).modPow(e, square));
    });
  }
}
