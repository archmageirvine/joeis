package irvine.oeis;

import java.util.function.IntToLongFunction;
import java.util.function.IntUnaryOperator;
import java.util.function.LongBinaryOperator;
import java.util.function.LongPredicate;

import irvine.math.z.Z;
import irvine.util.array.DynamicLongArray;
import irvine.util.array.LongDynamicByteArray;

/**
 * Count splits k + (n-k) satisfying a condition on two arithmetic functions.
 * @author Gregory Morse
 */
public class AdditiveSplitSequence extends Sequence1 {

  private final DynamicLongArray mLeft = new DynamicLongArray();
  private final DynamicLongArray mRight = new DynamicLongArray();
  private final IntToLongFunction mF;
  private final IntToLongFunction mG;
  private final IntUnaryOperator mLimit;
  private final LongBinaryOperator mCombine;
  private final LongPredicate mTest;
  private final LongDynamicByteArray mCache;
  private int mN = 0;

  /**
   * Construct the sequence.
   * @param f function of k
   * @param g function of n-k
   * @param limit largest k to test, starting at 1
   * @param combine form a candidate from the two values, or return a negative value to skip
   * @param test condition on the candidate
   * @param cache remember test results for densely occurring candidates
   */
  protected AdditiveSplitSequence(final IntToLongFunction f, final IntToLongFunction g, final IntUnaryOperator limit, final LongBinaryOperator combine, final LongPredicate test, final boolean cache) {
    mF = f;
    mG = g;
    mLimit = limit;
    mCombine = combine;
    mTest = test;
    mCache = cache ? new LongDynamicByteArray() : null;
  }

  private boolean accept(final long m) {
    if (mCache == null) {
      return mTest.test(m);
    }
    final byte value = mCache.get(m);
    if (value != 0) {
      return value > 0;
    }
    final boolean ok = mTest.test(m);
    mCache.set(m, (byte) (ok ? 1 : -1));
    return ok;
  }

  @Override
  public Z next() {
    ++mN;
    mLeft.set(mN, mF.applyAsLong(mN));
    mRight.set(mN, mG.applyAsLong(mN));
    final int limit = mLimit.applyAsInt(mN);
    int count = 0;
    for (int k = 1; k <= limit; ++k) {
      final long m = mCombine.applyAsLong(mLeft.get(k), mRight.get(mN - k));
      if (m >= 0 && accept(m)) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }
}
