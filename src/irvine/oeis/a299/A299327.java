package irvine.oeis.a299;

import irvine.math.z.Z;
import irvine.oeis.recur.BinaryPowerTowers;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A299327 Rectangular array by antidiagonals: row n gives the ranks of {2,3}-power towers in which the maximal runlength is n; see Comments.
 * @author Gregory Morse
 */
public class A299327 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A299327() {
    super(1, 1, 1, -1);
  }

  @Override
  public Z matrixElement(final int row, final int column) {
    return BinaryPowerTowers.rankAt(row, column, BinaryPowerTowers.Row.MAX_RUN);
  }
}
