package irvine.oeis.a373;

import java.util.BitSet;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A373390 a(n) = n for n &lt;= 3; for n &gt; 3, a(n) is the smallest unused positive number that is coprime to a(n-1) but has a common factor with at least one of a(1)...a(n-2).
 * @author Gregory Morse
 */
public class A373390 extends Sequence1 {

  private static final int LIMIT = 1 << 26;
  private static final int[] WHEEL_DIVISORS = {2, 3, 5, 6, 10, 15, 30};
  private final Fast mPrime = new Fast();
  private final BitSet mSmall = new BitSet();
  private final BitSet mUnavailableComposite = new BitSet();
  private final BitSet[] mWheel = new BitSet[31];
  private final int[] mWheelEnd = new int[mWheel.length];
  private final Set<Z> mLarge = new HashSet<>();
  private final Set<Z> mPendingPrimes = new TreeSet<>();
  private Z mLeast = Z.ONE;
  private Z mUnseen = Z.FIVE;
  private Z mPrevious = Z.ZERO;
  private int mSeed = 0;

  /**
   * Return the smallest unused number.
   * @return the smallest unused number
   */
  public Z leastUnused() {
    return mLeast;
  }

  private boolean used(final Z k) {
    return k.bitLength() <= 26 ? mSmall.get(k.intValue()) : mLarge.contains(k);
  }

  private void excludeComposite(final int k) {
    mUnavailableComposite.set(k);
    for (final int d : WHEEL_DIVISORS) {
      if (mWheel[d] != null) {
        mWheel[d].set(k);
      }
    }
  }

  private BitSet compositeCandidates(final long previous, final int stop) {
    final int d = (int) Functions.GCD.l(previous, 30);
    if (d == 1) {
      return mUnavailableComposite;
    }
    if (mWheel[d] == null) {
      mWheel[d] = (BitSet) mUnavailableComposite.clone();
    }
    if (stop > mWheelEnd[d]) {
      final int end = Math.min(LIMIT, Math.max(stop, 2 * mWheelEnd[d]));
      for (final int p : new int[] {2, 3, 5}) {
        if (d % p == 0) {
          for (int k = (mWheelEnd[d] + p - 1) / p * p; k < end; k += p) {
            mWheel[d].set(k);
          }
        }
      }
      mWheelEnd[d] = end;
    }
    return mWheel[d];
  }

  private Z choose() {
    // Introductions occur in increasing prime order: replace any fresh factor
    // by the least unseen prime, and delete every other factor except one old prime.
    Z p = Z.TWO;
    while (mPrevious.mod(p).isZero()) {
      p = mPrime.nextPrime(p);
    }
    final Z introduction = p.multiply(mUnseen);
    Z bound = introduction;
    for (final Z q : mPendingPrimes) {
      if (q.compareTo(bound) >= 0) {
        break;
      }
      if (!mPrevious.mod(q).isZero()) {
        bound = q;
        break;
      }
    }
    Z start = mLeast;
    if (start.bitLength() <= 26 && mPrevious.bitLength() < Long.SIZE) {
      final long prev = mPrevious.longValueExact();
      final int stop = bound.bitLength() <= 26 ? bound.intValue() : LIMIT;
      final BitSet unavailable = compositeCandidates(prev, stop);
      int k = unavailable.nextClearBit(start.intValue());
      for (; k < stop; k = unavailable.nextClearBit(k + 1)) {
        if (Functions.GCD.l(k, prev) == 1) {
          // Below p*q with p < q, any composite has an already known prime factor.
          if (!mPrime.isPrime(k)) {
            return Z.valueOf(k);
          }
          excludeComposite(k);
        }
      }
      start = Z.valueOf(k);
    }
    for (Z k = start; k.compareTo(bound) < 0; k = k.add(1)) {
      if (!used(k) && k.gcd(mPrevious).isOne() && !mPrime.isPrime(k)) {
        return k;
      }
    }
    if (bound.equals(introduction)) {
      mPendingPrimes.add(mUnseen);
      mUnseen = mPrime.nextPrime(mUnseen);
    } else {
      mPendingPrimes.remove(bound);
    }
    return bound;
  }

  @Override
  public Z next() {
    final Z term = mSeed < 3 ? Z.valueOf(++mSeed) : choose();
    if (term.bitLength() <= 26) {
      mSmall.set(term.intValue());
      excludeComposite(term.intValue());
    } else {
      mLarge.add(term);
    }
    while (used(mLeast)) {
      mLeast = mLeast.add(1);
    }
    mPrevious = term;
    return term;
  }
}
