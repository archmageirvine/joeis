package irvine.oeis;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Least multiple of n with a specified digit at position n from the left.
 * @author Gregory Morse
 */
public class NthDigitMultiple extends Sequence1 {
  private final int mDigit;
  private int mN = 0;
  private Z mPrefix = Z.ONE;

  /**
   * Construct the sequence.
   * @param digit the specified nonzero decimal digit
   */
  protected NthDigitMultiple(final int digit) {
    mDigit = digit;
  }

  @Override
  public Z next() {
    if (++mN == 1) {
      return Z.valueOf(mDigit);
    }
    mPrefix = mPrefix.multiply(10);
    Z low = mPrefix.add(mDigit);
    for (Z width = Z.ONE; ; width = width.multiply(10), low = low.multiply(10)) {
      // The allowed intervals for this length are [low+10*j*width, low+(10*j+1)*width).
      final long step = 10 * width.mod(mN) % mN;
      final long period = mN / Functions.GCD.l(mN, step);
      long residue = low.mod(mN);
      for (long j = 0; j < period; ++j) {
        final long adjust = residue == 0 ? 0 : mN - residue;
        if (width.compareTo(Z.valueOf(adjust)) > 0) {
          return low.add(width.multiply(10 * j)).add(adjust);
        }
        residue = (residue + step) % mN;
      }
    }
  }
}
