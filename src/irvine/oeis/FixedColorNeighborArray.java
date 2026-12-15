package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Colorings with one or two equal orthogonal neighbors at each cell
 * and the color of the upper left cell fixed.
 * @author Gregory Morse
 */
public class FixedColorNeighborArray extends UpperLeftTriangle {

  private final NeighborDegreeArray[] mPartitions;

  /**
   * Construct the array.
   * @param colors number of available colors
   */
  public FixedColorNeighborArray(final int colors) {
    super(1, 1, 1, -1);
    mPartitions = new NeighborDegreeArray[colors];
    for (int k = 0; k < colors; ++k) {
      mPartitions[k] = new NeighborDegreeArray(k + 1, NeighborDegreeArray.Degree.ONE_OR_TWO, false, 1);
    }
    hasRAM(true);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    Z total = Z.ZERO;
    Z labels = Z.ONE;
    Z previous = Z.ZERO;
    for (int j = 0; j < mPartitions.length; ++j) {
      // For exactly j+1 blocks, label the j remaining blocks injectively.
      final Z count = mPartitions[j].matrixElement(n, k);
      total = total.add(count.subtract(previous).multiply(labels));
      labels = labels.multiply(mPartitions.length - 1 - j);
      previous = count;
    }
    return total;
  }
}
