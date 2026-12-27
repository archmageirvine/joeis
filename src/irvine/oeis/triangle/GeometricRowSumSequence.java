package irvine.oeis.triangle;

import irvine.math.z.Z;
import irvine.oeis.Sequence;

/**
 * Row sums of a triangle weighted by powers of a fixed integer, with weight 1 on the diagonal.
 * @author Gregory Morse
 */
public class GeometricRowSumSequence extends RowSumSequence {

  private final int mBase;

  /**
   * Construct the sequence.
   * @param offset first index
   * @param triangle triangle read by rows
   * @param base base for the geometric weights
   */
  protected GeometricRowSumSequence(final int offset, final Sequence triangle, final int base) {
    super(offset, triangle);
    mBase = base;
  }

  @Override
  public Z next() {
    Z sum = mSeq.next();
    for (int k = 1; k <= mRow; ++k) {
      sum = sum.multiply(mBase).add(mSeq.next());
    }
    ++mRow;
    return sum;
  }
}
