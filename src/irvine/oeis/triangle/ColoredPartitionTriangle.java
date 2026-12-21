package irvine.oeis.triangle;

import java.util.function.IntToLongFunction;

import irvine.math.z.Z;

/**
 * Partitions by number of parts, with a prescribed number of colors for each part size.
 * @author Gregory Morse
 */
public class ColoredPartitionTriangle extends Triangle {

  private final IntToLongFunction mColors;

  /**
   * Construct the triangle.
   * @param colors number of colors available for a part of a given size
   */
  public ColoredPartitionTriangle(final IntToLongFunction colors) {
    mColors = colors;
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0) {
      return n == 0 ? Z.ONE : Z.ZERO;
    }
    // Logarithmic derivative in y of the product of (1-y*x^i)^(-colors(i)).
    Z sum = Z.ZERO;
    for (int j = 1; j <= k; ++j) {
      for (int i = 1; i <= (n - k) / j + 1; ++i) {
        sum = sum.add(get(n - i * j, k - j).multiply(mColors.applyAsLong(i)));
      }
    }
    return sum.divide(k);
  }
}
