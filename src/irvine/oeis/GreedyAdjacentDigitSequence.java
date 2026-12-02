package irvine.oeis;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;

/**
 * Lexicographically first distinct integers whose adjacent sums or products contain a specified digit.
 * @author Gregory Morse
 */
public class GreedyAdjacentDigitSequence extends AbstractSequence {
  private final Set<Long> mUsed = new HashSet<>();
  private final boolean mProduct;
  private final char mDigit;
  private long mFirstUnused;
  private Z mPrevious;

  /**
   * Construct the sequence.
   * @param offset first sequence index, also the smallest admissible integer
   * @param digit required decimal digit
   * @param product test the product rather than the sum
   */
  protected GreedyAdjacentDigitSequence(final int offset, final int digit, final boolean product) {
    super(offset);
    mFirstUnused = offset;
    mProduct = product;
    mDigit = (char) ('0' + digit);
  }

  @Override
  public Z next() {
    for (long k = mFirstUnused; ; ++k) {
      if (!mUsed.contains(k)) {
        final Z value = Z.valueOf(k);
        if (mPrevious == null || (mProduct ? mPrevious.multiply(value) : mPrevious.add(value)).toString().indexOf(mDigit) >= 0) {
          mUsed.add(k);
          while (mUsed.contains(mFirstUnused)) {
            ++mFirstUnused;
          }
          mPrevious = value;
          return value;
        }
      }
    }
  }
}
