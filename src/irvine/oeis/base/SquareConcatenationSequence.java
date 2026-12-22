package irvine.oeis.base;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Successively append the least greater integer that makes a square.
 * @author Gregory Morse
 */
public class SquareConcatenationSequence extends Sequence1 {

  private Z mPrevious;
  private boolean mFirst = true;

  /**
   * Construct the sequence.
   * @param start starting positive integer
   */
  protected SquareConcatenationSequence(final long start) {
    mPrevious = Z.valueOf(start);
  }

  /**
   * Determine the smallest suffix greater than a given nonnegative prefix.
   * @param prefix the decimal prefix
   * @return the suffix making the concatenation a perfect square
   */
  public static Z successor(final Z prefix) {
    final Z step = prefix.add(1);
    Z place = Z.TEN.pow(prefix.toString().length() - 1);
    Z minimum = step;
    while (true) {
      final Z block = prefix.multiply(place).multiply(10);
      final Z suffix = block.add(minimum).subtract(1).sqrt().add(1).square().subtract(block);
      if (suffix.compareTo(place.multiply(10)) < 0) {
        return suffix;
      }
      place = place.multiply(10);
      minimum = place;
    }
  }

  @Override
  public Z next() {
    if (mFirst) {
      mFirst = false;
    } else {
      mPrevious = successor(mPrevious);
    }
    return mPrevious;
  }
}
