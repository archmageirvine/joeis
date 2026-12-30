package irvine.oeis.transform;

import java.util.Arrays;
import java.util.function.LongPredicate;
import java.util.function.LongUnaryOperator;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Count positive decompositions n = k + m for which f(k) + g(m) passes a test.
 * A negative function value excludes that summand.
 * @author Gregory Morse
 */
public class MappedSumCountSequence extends AbstractSequence {

  private final LongUnaryOperator mLeft;
  private final LongUnaryOperator mRight;
  private final LongPredicate mTest;
  private long[] mA = new long[16];
  private long[] mB = new long[16];
  private int mN = 0;

  /**
   * Count ordered decompositions.
   * @param offset first index
   * @param left function of k
   * @param right function of m
   * @param test condition on the sum
   */
  public MappedSumCountSequence(final int offset, final LongUnaryOperator left, final LongUnaryOperator right, final LongPredicate test) {
    super(offset);
    mLeft = left;
    mRight = right;
    mTest = test;
  }

  /**
   * Count decompositions with k &lt;= m.
   * @param offset first index
   * @param function common function
   * @param test condition on the sum
   */
  public MappedSumCountSequence(final int offset, final LongUnaryOperator function, final LongPredicate test) {
    this(offset, function, null, test);
  }

  @Override
  public Z next() {
    do {
      if (++mN == mA.length) {
        mA = Arrays.copyOf(mA, 2 * mN);
        mB = Arrays.copyOf(mB, 2 * mN);
      }
      mA[mN] = mLeft.applyAsLong(mN);
      mB[mN] = mRight == null ? mA[mN] : mRight.applyAsLong(mN);
    } while (mN < getOffset());
    final int limit = mRight == null ? mN / 2 : mN - 1;
    long count = 0;
    for (int k = 1; k <= limit; ++k) {
      if (mA[k] >= 0 && mB[mN - k] >= 0 && mTest.test(Math.addExact(mA[k], mB[mN - k]))) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }
}
