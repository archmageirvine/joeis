package irvine.oeis.a090;

import java.util.BitSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import irvine.factor.factor.Jaguar;
import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A090252 The Two-Up sequence: a(n) is the least positive number not already used that is coprime to the previous floor(n/2) terms.
 * @author Gregory Morse
 */
public class A090252 extends Sequence1 {
  private static final int SMALL_BITS = 20;
  private final Fast mPrime = new Fast();
  private final Set<Z> mUsedComposites = new HashSet<>();
  private final Map<Long, Z[]> mPendingComposites = new HashMap<>();
  private final Set<Z> mBlocked = new HashSet<>();
  private final BitSet mBlockedSmall = new BitSet();
  private final int mFirst;
  private final boolean mSquareFree;
  private Z mUnusedPrime = Z.TWO;
  private Z mReleasedPrime = Z.ONE;
  private long mN = 0;
  private boolean mPrimeTerm = false;

  /** Construct the sequence. */
  public A090252() {
    this(1, false);
  }

  /**
   * Choose the allowed positive integers.
   * @param first starting value
   * @param squareFree restrict the terms to squarefree numbers
   */
  protected A090252(final int first, final boolean squareFree) {
    mFirst = first;
    mSquareFree = squareFree;
  }

  /**
   * Test whether the most recently generated term was prime.
   * @return true for a prime term
   */
  public boolean isPrimeTerm() {
    return mPrimeTerm;
  }

  private Z nextPrime(final Z p) {
    return p.bitLength() < 28 ? Z.valueOf(mPrime.nextPrime(p.longValue())) : mPrime.nextPrime(p);
  }

  private void setBlocked(final Z p, final boolean blocked) {
    if (p.bitLength() <= SMALL_BITS) {
      mBlockedSmall.set(p.intValueExact(), blocked);
    } else if (blocked) {
      mBlocked.add(p);
    } else {
      mBlocked.remove(p);
    }
  }

  private boolean isBlocked(final Z p) {
    return p.bitLength() <= SMALL_BITS ? mBlockedSmall.get(p.intValueExact()) : mBlocked.contains(p);
  }

  private Z availableAfter(final Z p) {
    Z q = nextPrime(p);
    while (q.compareTo(mReleasedPrime) <= 0 && isBlocked(q)) {
      q = nextPrime(q);
    }
    return q;
  }

  private Z leastUnused(final Z prefix, final Z first, Z bound) {
    for (Z p = first; p.compareTo(mReleasedPrime) <= 0; p = availableAfter(p)) {
      final Z value = prefix.multiply(p);
      if (value.compareTo(bound) >= 0) {
        break;
      }
      if (!mUsedComposites.contains(value)) {
        return value;
      }
      // Only a used product can have a multiple that beats the current bound.
      bound = leastUnused(value, mSquareFree ? availableAfter(p) : p, bound);
    }
    return bound;
  }

  private long availableAfter(final long p, final long released) {
    long q = mPrime.nextPrime(p);
    while (q <= released && (q < 1L << SMALL_BITS ? mBlockedSmall.get((int) q) : mBlocked.contains(Z.valueOf(q)))) {
      q = mPrime.nextPrime(q);
    }
    return q;
  }

  private long leastUnused(final long prefix, final long first, long bound, final long released) {
    for (long p = first; p <= released && p <= (bound - 1) / prefix; p = availableAfter(p, released)) {
      final long value = prefix * p;
      if (!mUsedComposites.contains(Z.valueOf(value))) {
        return value;
      }
      bound = leastUnused(value, mSquareFree ? availableAfter(p, released) : p, bound, released);
    }
    return bound;
  }

  private Z nextValue() {
    if (mUnusedPrime.bitLength() < Integer.SIZE) {
      final long released = mReleasedPrime.longValueExact();
      long best = mUnusedPrime.longValueExact();
      for (long p = availableAfter(1, released); p <= released && p * p < best; p = availableAfter(p, released)) {
        best = leastUnused(p, mSquareFree ? availableAfter(p, released) : p, best, released);
      }
      return Z.valueOf(best);
    }
    Z best = mUnusedPrime;
    for (Z p = availableAfter(Z.ONE);
         p.compareTo(mReleasedPrime) <= 0 && p.square().compareTo(best) < 0;
         p = availableAfter(p)) {
      best = leastUnused(p, mSquareFree ? availableAfter(p) : p, best);
    }
    return best;
  }

  @Override
  public Z next() {
    ++mN;
    if (mFirst == 1 && mN == 1) {
      return Z.ONE;
    }
    if (mFirst == 3 && mN <= 2) {
      mPrimeTerm = true;
      mUnusedPrime = Z.FIVE;
      return mN == 1 ? Z.THREE : Z.TWO;
    }
    if (mFirst == 3 && mN == 3) {
      mReleasedPrime = Z.THREE;
      setBlocked(Z.TWO, true);
    } else if (mFirst == 3 && mN == 5) {
      setBlocked(Z.TWO, false);
    } else if ((mN & 1) != 0 && mN > (mFirst == 1 ? 3 : 1)) {
      final Z[] released = mPendingComposites.remove(mN / 2);
      if (released == null) {
        // Primes enter and leave the window in increasing order.
        mReleasedPrime = nextPrime(mReleasedPrime);
      } else {
        for (final Z p : released) {
          setBlocked(p, false);
        }
      }
    }
    // An unused prime cannot be excluded: no multiple can precede its first use.
    // Smaller candidates are products of already released, unblocked primes.
    final Z best = nextValue();
    mPrimeTerm = best.equals(mUnusedPrime);
    if (mPrimeTerm) {
      mUnusedPrime = nextPrime(mUnusedPrime);
    } else {
      mUsedComposites.add(best);
      final Z[] factors = Jaguar.factor(best).toZArray();
      mPendingComposites.put(mN, factors);
      for (final Z p : factors) {
        setBlocked(p, true);
      }
    }
    return best;
  }
}
