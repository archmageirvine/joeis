package irvine.oeis.base;

import java.util.Arrays;
import java.util.Comparator;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Nonnegative integers grouped by digit length, with a stable ordering within each block.
 * @author Gregory Morse
 */
public class DigitLengthOrder extends Sequence0 {

  private final int mBase;
  private final Comparator<Integer> mOrder;
  private int mStart = 1;
  private Integer[] mBlock = {0};
  private int mPos = 0;

  /**
   * Construct the permutation.
   * @param base digit base
   * @param order comparison within a digit length, with ties broken by value
   */
  protected DigitLengthOrder(final int base, final Comparator<Integer> order) {
    mBase = base;
    mOrder = order;
  }

  @Override
  public Z next() {
    if (mPos == mBlock.length) {
      final int end = Math.multiplyExact(mStart, mBase);
      mBlock = new Integer[end - mStart];
      Arrays.setAll(mBlock, k -> mStart + k);
      Arrays.sort(mBlock, mOrder);
      mStart = end;
      mPos = 0;
    }
    return Z.valueOf(mBlock[mPos++]);
  }
}
