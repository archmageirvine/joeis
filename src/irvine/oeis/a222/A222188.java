package irvine.oeis.a222;

import irvine.math.group.DihedralGroup;
import irvine.math.polynomial.HararyMultiply;
import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A222188 Table read by antidiagonals: number of toroidal m X n binary arrays, allowing rotation and/or reflection of the rows and/or the columns.
 * @author Gregory Morse
 */
public class A222188 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A222188() {
    super(1);
  }

  /**
   * Count binary arrays up to independent row and column dihedral actions.
   * @param n number of rows
   * @param m number of columns
   * @return orbit count
   */
  public static Z count(final int n, final int m) {
    return DihedralGroup.cycleIndex(n).op(HararyMultiply.OP, DihedralGroup.cycleIndex(m)).eval(2).toZ();
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    return count(n, k);
  }
}
