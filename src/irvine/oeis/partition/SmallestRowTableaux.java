package irvine.oeis.partition;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.partition.FixedLengthPartition;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Counts standard Young tableaux with a prescribed last-row length.
 * @author Gregory Morse
 */
public class SmallestRowTableaux extends AbstractSequence {
  private final int mLength;
  private int mN;

  /**
   * Construct the sequence.
   * @param offset first sequence index
   * @param length length of the last row
   */
  protected SmallestRowTableaux(final int offset, final int length) {
    super(offset);
    mN = offset - 1;
    mLength = length;
  }

  /**
   * Apply the hook-length formula, accumulating several factors per Z product.
   * @param shape partition in decreasing order
   * @param factorial factorial of its size
   * @return number of standard tableaux of this shape
   */
  public static Z tableaux(final int[] shape, final Z factorial) {
    Z product = Z.ONE;
    long partial = 1;
    final long bound = Long.MAX_VALUE / (shape[0] + shape.length - 1L);
    for (int i = 0; i < shape.length; ++i) {
      int bottom = shape.length - 1;
      for (int j = 1; j <= shape[i]; ++j) {
        while (shape[bottom] < j) {
          --bottom;
        }
        final long hook = 1L + shape[i] - j + bottom - i;
        if (partial > bound) {
          product = product.multiply(partial);
          partial = 1;
        }
        partial *= hook;
      }
    }
    return factorial.divide(product.multiply(partial));
  }

  @Override
  public Z next() {
    final int n = ++mN;
    if (n < mLength) {
      return Z.ZERO;
    }
    if (n == mLength) {
      return Z.ONE;
    }
    final Z factorial = Functions.FACTORIAL.z(n);
    Z total = Z.ZERO;
    for (int rows = 2; rows <= n / mLength; ++rows) {
      // Remove the last row, then enumerate the remaining parts of size at least mLength.
      final FixedLengthPartition partitions = new FixedLengthPartition(n - mLength, rows - 1, mLength);
      int[] remaining;
      while ((remaining = partitions.next()) != null) {
        final int[] shape = Arrays.copyOf(remaining, rows);
        shape[rows - 1] = mLength;
        total = total.add(tableaux(shape, factorial));
      }
    }
    return total;
  }
}
