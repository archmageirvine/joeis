package irvine.oeis.a299;

import irvine.math.z.Z;
import irvine.oeis.recur.BinaryPowerTowers;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A299324 Rectangular array by antidiagonals: row n gives the ranks of {2,3}-power towers in which the number of 3's is n; see Comments.
 * @author Gregory Morse
 */
public class A299324 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A299324() {
    super(1, 1, 1, -1);
  }

  @Override
  public Z matrixElement(final int row, final int column) {
    return BinaryPowerTowers.rankAt(row, column, BinaryPowerTowers.Row.COUNT_THREE);
  }
}
