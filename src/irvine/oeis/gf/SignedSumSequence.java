package irvine.oeis.gf;

import java.util.Arrays;
import java.util.function.IntUnaryOperator;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Count sign assignments to successive prefixes of a positive integer sequence.
 * @author Gregory Morse
 */
public class SignedSumSequence extends AbstractSequence {

  private final IntUnaryOperator mWeight;
  private final int mStride;
  private final boolean mFixedFirst;
  private final IntUnaryOperator mTarget;
  private Z[] mCounts = {Z.ONE};
  private int mDegree = 0;
  private int mFixed = 0;
  private int mK = 0;
  private int mN;

  /**
   * Construct the sequence.
   * @param offset first index
   * @param weight summand at position k, starting at 1
   * @param stride number of summands per index
   * @param fixedFirst whether the first sign must be positive
   * @param target desired sum at index n
   */
  public SignedSumSequence(final int offset, final IntUnaryOperator weight, final int stride, final boolean fixedFirst, final IntUnaryOperator target) {
    super(offset);
    mN = offset - 1;
    mWeight = weight;
    mStride = stride;
    mFixedFirst = fixedFirst;
    mTarget = target;
  }

  private void include(final int w) {
    // Multiply by (1 + x^w). Complementary subsets give equal coefficients,
    // so retain only the lower half and reflect the old tail before updating.
    final int degree = Math.addExact(mDegree, w);
    mCounts = Arrays.copyOf(mCounts, degree / 2 + 1);
    for (int j = degree / 2; j > mDegree / 2; --j) {
      final Z t = j > mDegree ? Z.ZERO : mCounts[mDegree - j];
      mCounts[j] = j < w ? t : t.add(mCounts[j - w]);
    }
    for (int j = mDegree / 2; j >= w; --j) {
      mCounts[j] = mCounts[j].add(mCounts[j - w]);
    }
    mDegree = degree;
  }

  @Override
  public Z next() {
    final int length = ++mN * mStride;
    while (mK < length) {
      final int w = mWeight.applyAsInt(++mK);
      if (mK == 1 && mFixedFirst) {
        mFixed = w;
      } else {
        include(w);
      }
    }
    final int diff = mDegree - Math.abs(mTarget.applyAsInt(mN) - mFixed);
    return diff < 0 || (diff & 1) != 0 ? Z.ZERO : mCounts[diff / 2];
  }
}
