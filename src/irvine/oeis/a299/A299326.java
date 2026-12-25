package irvine.oeis.a299;

import irvine.math.z.Z;
import irvine.oeis.recur.BinaryPowerTowers;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A299326 Rectangular array by antidiagonals: row n gives the ranks of {2,3}-power towers that start with n 3's, for n &gt;= 1; see Comments.
 * @author Gregory Morse
 */
public class A299326 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A299326() {
    super(1, 1, 1, -1);
  }

  @Override
  public Z matrixElement(final int row, final int column) {
    return BinaryPowerTowers.rankAt(row, column, BinaryPowerTowers.Row.INITIAL_THREE);
  }
}
