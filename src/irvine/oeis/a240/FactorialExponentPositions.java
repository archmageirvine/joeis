package irvine.oeis.a240;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Exponents first attained at a specified prime in the factorial valuations defining A240751.
 * @author Gregory Morse
 */
public class FactorialExponentPositions extends Sequence1 {

  private static final int BLOCK_SIZE = 1 << 20;

  private static final class Valuation {
    private final long mPrime;
    private long mQuotient = 1;
    private long mExponent = 1;

    private Valuation(final long prime) {
      mPrime = prime;
    }

    private void advance() {
      long k = ++mQuotient;
      int delta = 1;
      if (mPrime == 2) {
        delta += Long.numberOfTrailingZeros(k);
      } else {
        while (k % mPrime == 0) {
          ++delta;
          k /= mPrime;
        }
      }
      mExponent = Math.addExact(mExponent, delta);
    }
  }

  private final List<Valuation> mEarlier = new ArrayList<>();
  private final Valuation mTarget;
  private final BitSet mCovered = new BitSet(BLOCK_SIZE);
  private long mStart;
  private long mEnd;

  /**
   * Construct the exponent filter.
   * @param prime the prime required at first attainment
   */
  protected FactorialExponentPositions(final int prime) {
    final Fast primes = new Fast();
    for (long p = 2; p < prime; p = primes.nextPrime(p)) {
      mEarlier.add(new Valuation(p));
    }
    mTarget = new Valuation(prime);
  }

  private void advanceBlock() {
    mStart = mEnd;
    mEnd = Math.addExact(mEnd, BLOCK_SIZE);
    mCovered.clear();
    for (final Valuation v : mEarlier) {
      while (v.mExponent < mEnd) {
        mCovered.set((int) (v.mExponent - mStart));
        v.advance();
      }
    }
  }

  @Override
  public Z next() {
    // At k = p*m the valuation increases by 1 + v_p(m).
    // If a smaller prime attains the same exponent, its first attainment
    // occurs at a smaller factorial argument (as in A240751).
    while (true) {
      final long e = mTarget.mExponent;
      mTarget.advance();
      while (e >= mEnd) {
        advanceBlock();
      }
      if (!mCovered.get((int) (e - mStart))) {
        return Z.valueOf(e);
      }
    }
  }
}
