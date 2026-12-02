package irvine.oeis;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Counts binary grids forbidding one ordered pair at distance two in
 * each direction, when at least one of the pairs has unequal entries.
 * @author Gregory Morse
 */
public class DistanceTwoBinaryGrid extends UpperLeftTriangle {
  private final boolean mHorizontalMonotone;
  private final boolean mVerticalMonotone;

  /**
   * Construct the array of rectangle counts read by antidiagonals.
   * @param offset sequence offset
   * @param row first row dimension
   * @param col first column dimension
   * @param horizontalMonotone the forbidden horizontal pair has unequal entries
   * @param verticalMonotone the forbidden vertical pair has unequal entries
   */
  public DistanceTwoBinaryGrid(final int offset, final int row, final int col,
                               final boolean horizontalMonotone, final boolean verticalMonotone) {
    super(offset, row, col, -1);
    if (!horizontalMonotone && !verticalMonotone) {
      throw new IllegalArgumentException("At least one direction must be monotone");
    }
    mHorizontalMonotone = horizontalMonotone;
    mVerticalMonotone = verticalMonotone;
    hasRAM(true);
  }

  private Z parityGrid(final int n, final int k) {
    if (mHorizontalMonotone && mVerticalMonotone) {
      // The boundary of the ones is a monotone lattice path.
      return Binomial.binomial((long) n + k, n);
    }
    // Two adjacent monotone lines cannot both contain the forbidden
    // repeated bit: if they did, they would share one end with that bit.
    final int lines = mHorizontalMonotone ? n : k;
    final int length = mHorizontalMonotone ? k : n;
    Z previous = Z.ONE;
    Z total = Z.ONE;
    for (int j = 0; j < lines; ++j) {
      final Z next = total.add(previous.multiply(length));
      previous = total;
      total = next;
    }
    return total;
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    // No forbidden pair joins distinct row/column parity classes.
    return parityGrid((n + 1) / 2, (k + 1) / 2).multiply(parityGrid((n + 1) / 2, k / 2))
      .multiply(parityGrid(n / 2, (k + 1) / 2)).multiply(parityGrid(n / 2, k / 2));
  }
}
