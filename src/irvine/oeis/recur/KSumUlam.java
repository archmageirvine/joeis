package irvine.oeis.recur;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Generalized Ulam numbers using unique sums of a fixed number of distinct earlier terms.
 * @author Gregory Morse
 */
public class KSumUlam extends Sequence1 {

  private final int mK;
  private final int mFinalSeed;
  private final Z[] mUnique;
  private final Z[] mMultiple;
  private int mLast = 0;
  private int mTerms = 0;
  private int mSeeds = 0;

  /**
   * Construct the sequence, starting with the integers from 1 through k.
   * @param k number of distinct summands
   */
  public KSumUlam(final int k) {
    this(k, k);
  }

  /**
   * Construct the sequence with seeds 1 through k - 1, then a different last seed.
   * @param k number of distinct summands
   * @param finalSeed greatest seed
   */
  protected KSumUlam(final int k, final int finalSeed) {
    mK = k;
    mFinalSeed = finalSeed;
    mUnique = new Z[k + 1];
    mMultiple = new Z[k + 1];
    Arrays.fill(mUnique, Z.ZERO);
    Arrays.fill(mMultiple, Z.ZERO);
    mUnique[0] = Z.ONE;
  }

  private void update(final int t) {
    for (int j = Math.min(mK, ++mTerms); j > 0; --j) {
      // Descending cardinalities ensure each new term is used at most once.
      final Z single = mUnique[j - 1].shiftLeft(t);
      mMultiple[j] = mMultiple[j].or(mMultiple[j - 1].shiftLeft(t)).or(mUnique[j].and(single));
      mUnique[j] = mUnique[j].xor(single).andNot(mMultiple[j]);
    }
  }

  @Override
  public Z next() {
    if (mSeeds < mK) {
      mLast = ++mSeeds == mK ? mFinalSeed : mSeeds;
      return Z.valueOf(mLast);
    }
    if (mTerms == 0) {
      for (int j = 1; j <= mK; ++j) {
        update(j == mK ? mFinalSeed : j);
      }
    }
    // The sum of the k greatest terms is unique and greater than mLast.
    final int start = Math.incrementExact(mLast);
    mLast = Math.addExact(start, mUnique[mK].shiftRight(start).getLowestSetBit());
    update(mLast);
    return Z.valueOf(mLast);
  }
}
