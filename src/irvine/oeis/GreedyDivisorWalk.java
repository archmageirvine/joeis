package irvine.oeis;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;

/**
 * Greedy walks through distinct integers along ordinary or unitary divisibility edges.
 * @author Gregory Morse
 */
public abstract class GreedyDivisorWalk extends Sequence1 {

  private final Fast mPrimes = new Fast();
  private final boolean mUnitary;
  private final Map<Z, Z> mLeast = new HashMap<>();
  private final Set<Z> mUsed = new HashSet<>();
  private Z mLast = null;

  /**
   * Construct the walk.
   * @param unitary restrict the search to unitary divisors
   */
  protected GreedyDivisorWalk(final boolean unitary) {
    mUnitary = unitary;
  }

  /**
   * Return the smallest unused divisor, or zero if none remains.
   * @param n number to test
   * @return the smallest available divisor
   */
  protected Z least(final Z n) {
    final Z cached = mLeast.get(n);
    if (cached != null && !mUsed.contains(cached)) {
      return cached;
    }
    // Every proper divisor divides some n/p (n/p^e in the unitary case).
    Z best = mUsed.contains(n) ? Z.ZERO : n;
    // The walks build smooth numbers. Strip one prime power at a time.
    Z m = n;
    for (long p = 2; !m.isOne(); p = mPrimes.nextPrime(p)) {
      if (m.mod(p) != 0) {
        continue;
      }
      Z q = Z.valueOf(p);
      m = m.divide(p);
      while (m.mod(p) == 0) {
        m = m.divide(p);
        if (mUnitary) {
          q = q.multiply(p);
        }
      }
      final Z d = least(n.divide(q));
      if (!d.isZero() && (best.isZero() || d.compareTo(best) < 0)) {
        best = d;
      }
    }
    mLeast.put(n, best);
    return best;
  }

  /**
   * Test whether a term has already appeared.
   * @param n term
   * @return true if used
   */
  protected boolean used(final Z n) {
    return mUsed.contains(n);
  }

  /**
   * Choose the next term following the given integer.
   * @param n previous term
   * @return next term
   */
  protected abstract Z select(Z n);

  @Override
  public Z next() {
    // Exhausted branches stay exhausted. Discard other cached minima
    // when the cache grows beyond twice the number of visited terms.
    if (mLeast.size() > 2L * mUsed.size()) {
      mLeast.entrySet().removeIf(e -> !e.getValue().isZero());
    }
    mLast = mLast == null ? Z.ONE : select(mLast);
    mUsed.add(mLast);
    return mLast;
  }
}
