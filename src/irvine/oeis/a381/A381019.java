package irvine.oeis.a381;

import java.util.BitSet;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

import irvine.factor.factor.Jaguar;
import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;

/**
 * A381019 a(n) is the smallest positive integer not yet in the sequence such that a(n) is relatively prime to a(n-i) for all 1 &lt;= i &lt;= min(a(n), n-1).
 * @author Gregory Morse
 */
public class A381019 extends Sequence1 {

  private static final class Candidate {
    private final Z mValue;
    private final Z[] mFactors;
    private Z mDue;

    private Candidate(final Z value) {
      mValue = value;
      mFactors = Jaguar.factor(value).toZArray();
    }
  }

  private final Fast mPrimes = new Fast();
  private final Map<Z, Z> mLast = new HashMap<>();
  private final PriorityQueue<Candidate> mSleeping = new PriorityQueue<>(Comparator.comparing(c -> c.mDue));
  private final PriorityQueue<Candidate> mReady = new PriorityQueue<>(Comparator.comparing(c -> c.mValue));
  private final BitSet mUsedSmall = new BitSet();
  private final Set<Z> mUsedLarge = new HashSet<>();
  private Z mN = Z.ZERO;
  private Z mPrime = Z.TWO;
  private Z mMissing = Z.ONE;
  private boolean mComposite;

  /**
   * Return the smallest value not yet emitted.
   * @return first unused positive integer
   */
  public Z leastUnused() {
    return mMissing;
  }

  /**
   * Test whether the last term was composite.
   * @return true for a composite term
   */
  public boolean composite() {
    return mComposite;
  }

  private void update(final Candidate candidate) {
    Z latest = Z.ZERO;
    for (final Z p : candidate.mFactors) {
      latest = latest.max(mLast.get(p));
    }
    candidate.mDue = latest.add(candidate.mValue).add(1);
    if (candidate.mDue.compareTo(mN) <= 0) {
      mReady.add(candidate);
    } else {
      mSleeping.add(candidate);
    }
  }

  private Z choose() {
    // The least unseen prime is eligible and strictly smaller than any
    // composite it divides. Primes are therefore emitted in order.
    // At position n the least unseen prime is at least n, by distinctness.
    // Any other composite k cannot occur by position k+1: its prime
    // factors have already appeared, at positions at least two.
    final Z newCandidate = mN.subtract(2);
    if (newCandidate.compareTo(Z.FOUR) >= 0 && !mPrimes.isPrime(newCandidate)) {
      update(new Candidate(newCandidate));
    }
    while (!mSleeping.isEmpty() && mSleeping.peek().mDue.compareTo(mN) <= 0) {
      update(mSleeping.remove());
    }
    while (!mReady.isEmpty()) {
      final Candidate candidate = mReady.remove();
      boolean legal = true;
      for (final Z p : candidate.mFactors) {
        if (mN.subtract(mLast.get(p)).compareTo(candidate.mValue) <= 0) {
          legal = false;
          break;
        }
      }
      if (legal) {
        for (final Z p : candidate.mFactors) {
          mLast.put(p, mN);
        }
        mComposite = true;
        return candidate.mValue;
      }
      update(candidate);
    }
    final Z result = mPrime;
    mLast.put(result, mN);
    mPrime = mPrimes.nextPrime(mPrime);
    mComposite = false;
    return result;
  }

  private boolean used(final Z value) {
    if (value.isOne()) {
      return true;
    }
    return (value.bitLength() <= 26 ? mUsedSmall.get(value.intValue()) : mUsedLarge.contains(value))
      || (value.compareTo(mPrime) < 0 && mPrimes.isPrime(value));
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    final Z term = mN.isOne() ? Z.ONE : choose();
    if (mComposite) {
      if (term.bitLength() <= 26) {
        mUsedSmall.set(term.intValue());
      } else {
        mUsedLarge.add(term);
      }
    }
    while (used(mMissing)) {
      mMissing = mMissing.add(1);
    }
    return term;
  }

  /** Inverse index of the permutation, also supporting individual lookups. */
  public static class Inverse extends Sequence1 implements DirectSequence {

    private final A381019 mA = new A381019();
    private final Map<Z, Z> mPositions = new HashMap<>();
    private Z mN = Z.ZERO;
    private Z mIndex = Z.ZERO;

    @Override
    public Z a(final Z n) {
      // Every positive integer occurs (Russ Cox's proof linked from A381019).
      Z position;
      while ((position = mPositions.get(n)) == null) {
        final Z value = mA.next();
        mIndex = mIndex.add(1);
        mPositions.put(value, mIndex);
      }
      return position;
    }

    @Override
    public Z a(final long n) {
      return a(Z.valueOf(n));
    }

    @Override
    public Z next() {
      mN = mN.add(1);
      return a(mN);
    }
  }
}
