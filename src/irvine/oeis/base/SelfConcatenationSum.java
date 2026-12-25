package irvine.oeis.base;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Partial sums given by successive prefixes of the concatenation of the terms.
 * @author Gregory Morse
 */
public class SelfConcatenationSum extends Sequence1 {

  private final int mBase;
  private final int mSeed;
  private final StringBuilder mDigits = new StringBuilder();
  private int mPosition = 0;
  private Z mPrefix = Z.ZERO;

  /**
   * Construct the sequence.
   * @param base radix
   * @param seed first term, a single nonzero digit
   */
  protected SelfConcatenationSum(final int base, final int seed) {
    mBase = base;
    mSeed = seed;
  }

  @Override
  public Z next() {
    // At positions 1 and 2, the leading digit is the seed. Subsequent
    // digits are already available from the earlier terms.
    final int digit = mPosition < 2 ? mSeed : Character.digit(mDigits.charAt(mPosition), mBase);
    final Z prefix = mPrefix.multiply(mBase).add(digit);
    final Z term = prefix.subtract(mPrefix);
    mDigits.append(term.toString(mBase));
    mPrefix = prefix;
    ++mPosition;
    return term;
  }
}
