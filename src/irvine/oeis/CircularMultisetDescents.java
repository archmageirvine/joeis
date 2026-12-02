package irvine.oeis;

import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Counts words with a fixed multiplicity for each symbol and a prescribed number
 * of descents, including the comparison from the last symbol to the first.
 * @author Gregory Morse
 */
public class CircularMultisetDescents extends AbstractSequence {
  private final int mCopies;
  private final int mDescents;
  private int mN;

  /**
   * Construct the sequence.
   * @param offset first alphabet size
   * @param copies copies of each symbol
   * @param descents number of circular descents
   */
  protected CircularMultisetDescents(final int offset, final int copies, final int descents) {
    super(offset);
    mN = offset - 1;
    mCopies = copies;
    mDescents = descents;
  }

  @Override
  public Z next() {
    ++mN;
    // One in n distinguished positions ends in the least symbol by rotation.
    // For those words the wraparound contributes no descent. Label successive
    // runs weakly increasingly, with a strict increase at every descent.
    // If the highest label is k, only copies of the least symbol may have it.
    final long length = (long) mCopies * mN;
    Z sum = Z.ZERO;
    for (int j = 0; j <= mDescents; ++j) {
      final int k = mDescents - j;
      final Z term = Binomial.binomial(k + mCopies - 1L, mCopies - 1)
        .multiply(Binomial.binomial(k + mCopies - 1L, mCopies).pow(mN - 1))
        .multiply(Binomial.binomial(length, j));
      sum = (j & 1) == 0 ? sum.add(term) : sum.subtract(term);
    }
    return sum.multiply(mN);
  }
}
