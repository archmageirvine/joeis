package irvine.oeis;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;

/**
 * Least unused positive integer sharing a nontrivial factor with each specified number.
 * @author Gregory Morse
 */
public abstract class GreedySharedFactors extends Sequence1 {

  private final Set<Z> mUsed = new HashSet<>();
  private final Map<Z, Z> mCursor = new HashMap<>();
  private final long[] mInitial;
  private Z mLast;
  private Z mPrevious;

  protected GreedySharedFactors(final long... initial) {
    mInitial = initial.clone();
  }

  protected abstract Z[] targets(final Z previous, final Z last);

  // Choose one prime per target. The admissible numbers are the union
  // of the multiples of the resulting least common multiples.
  private Z least(final Z[][] primes, final int k, final Z step) {
    if (k == primes.length) {
      Z v = mCursor.getOrDefault(step, step);
      while (mUsed.contains(v)) {
        v = v.add(step);
      }
      mCursor.put(step, v);
      return v;
    }
    Z best = null;
    for (final Z p : primes[k]) {
      final Z v = least(primes, k + 1, step.lcm(p));
      if (best == null || v.compareTo(best) < 0) {
        best = v;
      }
    }
    return best;
  }

  @Override
  public Z next() {
    final Z next;
    if (mUsed.size() < mInitial.length) {
      next = Z.valueOf(mInitial[mUsed.size()]);
    } else {
      final Z[] t = targets(mPrevious, mLast);
      final Z[][] primes = new Z[t.length][];
      for (int k = 0; k < t.length; ++k) {
        primes[k] = Jaguar.factor(t[k]).toZArray();
      }
      next = least(primes, 0, Z.ONE);
    }
    mUsed.add(next);
    mPrevious = mLast;
    mLast = next;
    return next;
  }
}
