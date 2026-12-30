package irvine.oeis.a360;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.array.DynamicIntArray;

/**
 * A360179 a(1) = 1. Thereafter if a(n-1) is a novel term, a(n) = d(a(n-1)); otherwise a(n) = a(n-1) + d(u), where d is the divisor function A000005 and u is the smallest unstarred prior term (each time we use a prior term we star it, and starred terms cannot be reused).
 * @author Gregory Morse
 */
public class A360179 extends Sequence1 {

  private final DynamicIntArray mCount = new DynamicIntArray();
  private final DynamicIntArray mTau = new DynamicIntArray();
  private int mLeast = 1;
  private int mNext = 1;
  private long mPosition = 0;

  /**
   * Test whether a term has already appeared.
   * @param n term
   * @return true if seen
   */
  protected boolean seen(final int n) {
    return mTau.get(n) != 0;
  }

  /**
   * Return the current position in the original sequence.
   * @return position
   */
  protected long position() {
    return mPosition;
  }

  private int advance(final boolean novelOnly) {
    while (true) {
      final int t = mNext;
      ++mPosition;
      mCount.increment(t);
      if (!seen(t)) {
        mNext = Functions.SIGMA0.i(t);
        mTau.set(t, mNext);
        mLeast = Math.min(mLeast, t);
        return t;
      }
      // Star a prior copy before considering the current term as a new minimum.
      mNext = Math.addExact(t, mTau.get(mLeast));
      mCount.add(mLeast, -1);
      mLeast = Math.min(mLeast, t);
      while (mCount.get(mLeast) == 0) {
        ++mLeast;
      }
      if (!novelOnly) {
        return t;
      }
    }
  }

  /**
   * Advance to the next first occurrence without boxing intermediate terms.
   * @return novel term
   */
  protected int nextNovel() {
    return advance(true);
  }

  @Override
  public Z next() {
    return Z.valueOf(advance(false));
  }
}
