package irvine.oeis.recur;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Counts primitive representations as a sum of three squares, ignoring order and signs.
 * @author Gregory Morse
 */
public class PrimitiveThreeSquares extends AbstractSequence {

  private final int mFirst;
  private final int mStep;
  private int[] mCounts = new int[1];
  private int mN;

  /**
   * Choose the allowed summands.
   * @param offset first sequence index
   * @param zero whether zero may occur
   * @param distinct whether the squares must be distinct
   */
  protected PrimitiveThreeSquares(final int offset, final boolean zero, final boolean distinct) {
    super(offset);
    mN = offset - 1;
    mFirst = zero ? 0 : 1;
    mStep = distinct ? 1 : 0;
  }

  @Override
  public Z next() {
    if (++mN >= mCounts.length) {
      final int size = 2 * mCounts.length;
      final int[] counts = new int[size];
      for (int a = mFirst; 3L * a * a < size; ++a) {
        final int a2 = a * a;
        for (int b = a + mStep; a2 + 2L * b * b < size; ++b) {
          final int base = a2 + b * b;
          final int g = Functions.GCD.i(a, b);
          for (int c = b + mStep; (long) c * c < size - base; ++c) {
            if (Functions.GCD.i(g, c) == 1) {
              ++counts[base + c * c];
            }
          }
        }
      }
      mCounts = counts;
    }
    return Z.valueOf(mCounts[mN]);
  }
}
