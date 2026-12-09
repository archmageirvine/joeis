package irvine.oeis;

import java.util.function.IntPredicate;

import irvine.math.z.Z;

/**
 * Ranks of compositions whose alternating sum satisfies a predicate.
 * The parts are the lengths of the blocks starting at 1 in the binary rank.
 * @author Gregory Morse
 */
public class AlternatingCompositionSequence extends AbstractSequence {
  private final boolean mReverse;
  private final IntPredicate mPredicate;
  private Z mRank = Z.NEG_ONE;

  /**
   * Select ranks by the alternating sum from the first or the last part.
   * @param offset sequence offset
   * @param reverse true if the alternating sum starts at the last part
   * @param predicate test on the alternating sum
   */
  protected AlternatingCompositionSequence(final int offset, final boolean reverse, final IntPredicate predicate) {
    super(offset);
    mReverse = reverse;
    mPredicate = predicate;
  }

  static int alternatingSum(final Z rank, final boolean reverse) {
    int sum = 0;
    int sign = 1;
    final int length = rank.bitLength();
    for (int k = 0; k < length; ++k) {
      sum += sign;
      if (rank.testBit(k)) {
        sign = -sign;
      }
    }
    return reverse || sign < 0 ? sum : -sum;
  }

  @Override
  public Z next() {
    do {
      mRank = mRank.add(1);
    } while (!mPredicate.test(alternatingSum(mRank, mReverse)));
    return mRank;
  }
}
