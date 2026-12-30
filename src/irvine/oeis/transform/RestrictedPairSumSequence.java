package irvine.oeis.transform;

import java.util.BitSet;
import java.util.function.IntPredicate;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Count representations n = k + m with independent restrictions on the nonnegative summands.
 * @author Gregory Morse
 */
public class RestrictedPairSumSequence extends AbstractSequence {

  private final IntPredicate mLeft;
  private final IntPredicate mRight;
  private final BitSet mStarts = new BitSet();
  private final BitSet mEnds = new BitSet();
  private int mN = -1;

  /**
   * Count ordered representations.
   * @param offset first index
   * @param left condition on k
   * @param right condition on m
   */
  public RestrictedPairSumSequence(final int offset, final IntPredicate left, final IntPredicate right) {
    super(offset);
    mLeft = left;
    mRight = right;
  }

  /**
   * Count representations with k &lt;= m.
   * @param offset first index
   * @param condition common condition
   */
  public RestrictedPairSumSequence(final int offset, final IntPredicate condition) {
    this(offset, condition, null);
  }

  /**
   * Additional condition on an otherwise admissible pair.
   * @param k first summand
   * @param m second summand
   * @return whether to count the pair
   */
  protected boolean acceptPair(final int k, final int m) {
    return true;
  }

  @Override
  public Z next() {
    do {
      ++mN;
      mStarts.set(mN, mLeft.test(mN));
      mEnds.set(mN, mRight == null ? mStarts.get(mN) : mRight.test(mN));
    } while (mN < getOffset());
    final int limit = mRight == null ? mN / 2 : mN;
    long count = 0;
    for (int k = mStarts.nextSetBit(0); k >= 0 && k <= limit; k = mStarts.nextSetBit(k + 1)) {
      if (mEnds.get(mN - k) && acceptPair(k, mN - k)) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }
}
