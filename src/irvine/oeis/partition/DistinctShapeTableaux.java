package irvine.oeis.partition;

import irvine.math.partition.FixedLengthPartition;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Standard Young tableaux on shapes with a prescribed minimum difference between parts.
 * @author Gregory Morse
 */
public class DistinctShapeTableaux extends AbstractSequence {

  private final int mLength;
  private final int mGap;
  private int mN;

  /**
   * Construct the sequence.
   * @param length number of parts, or zero to sum over all lengths
   * @param gap minimum difference between successive parts
   */
  public DistinctShapeTableaux(final int length, final int gap) {
    super(length + gap * length * (length - 1) / 2);
    mLength = length;
    mGap = gap;
    mN = getOffset() - 1;
  }

  /**
   * Count tableaux with the given constraints.
   * @param n number of cells
   * @param k number of parts
   * @param gap minimum difference between successive parts
   * @param max largest allowed part
   * @return count of tableaux
   */
  public static Z count(final int n, final int k, final int gap, final int max) {
    // Removing the staircase gap * (k-1, ..., 1, 0) leaves an ordinary partition.
    final int left = n - gap * k * (k - 1) / 2;
    final int bound = max - gap * (k - 1);
    if (left < k || (long) k * bound < left) {
      return Z.ZERO;
    }
    final FixedLengthPartition part = new FixedLengthPartition(left, k, 1, bound);
    Z sum = Z.ZERO;
    int[] shape;
    while ((shape = part.next()) != null) {
      for (int j = 0; j < shape.length; ++j) {
        shape[j] += gap * (k - 1 - j);
      }
      sum = sum.add(IntegerPartition.numStandardYoungTableaux(shape));
    }
    return sum;
  }

  @Override
  public Z next() {
    ++mN;
    if (mLength != 0) {
      return count(mN, mLength, mGap, mN);
    }
    Z sum = Z.ZERO;
    for (int k = 0; k + mGap * k * (k - 1L) / 2 <= mN; ++k) {
      sum = sum.add(count(mN, k, mGap, mN));
    }
    return sum;
  }
}
