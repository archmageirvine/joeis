package irvine.oeis.recur;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Greedy sequences starting with consecutive positive integers and selecting unused multiples.
 * @author Gregory Morse
 */
public abstract class LeastUnusedMultipleSequence extends Sequence1 {

  private final Map<Z, Z> mCursor = new HashMap<>();
  private final Set<Z> mUsed = new HashSet<>();
  private final int mInitial;
  private Z mFirst = Z.ONE;
  private Z mSecond = Z.ONE;
  private Z mLast = Z.ONE;

  protected LeastUnusedMultipleSequence(final int initial) {
    mInitial = initial;
  }

  protected boolean used(final Z n) {
    return mUsed.contains(n);
  }

  protected Z multiple(final Z d) {
    Z t = mCursor.getOrDefault(d, d);
    while (used(t)) {
      t = t.add(d);
    }
    mCursor.put(d, t);
    return t;
  }

  protected static Z firstMissingPrime(final Z n) {
    long p = 2;
    while (n.mod(p) == 0) {
      p = Functions.NEXT_PRIME.l(p);
    }
    return Z.valueOf(p);
  }

  protected abstract Z select(Z h, Z i, Z j);

  @Override
  public Z next() {
    final Z t = mUsed.size() < mInitial ? Z.valueOf(mUsed.size() + 1L) : select(mFirst, mSecond, mLast);
    mUsed.add(t);
    mFirst = mSecond;
    mSecond = mLast;
    mLast = t;
    return t;
  }
}
