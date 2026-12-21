package irvine.oeis.a384;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A384878 Position of first appearance of n in the flattened version of the triangle A384877, whose m-th row lists the lengths of maximal anti-runs in the binary indices of m.
 * @author Gregory Morse
 */
public class A384878 extends Sequence1 {

  // The first row containing n is m = (4^n - 1)/3, with alternating bits.
  // Each positive row has length 1 plus the number of adjacent pairs of ones.
  // Grouping the rows before 4m+1 by their last two bits gives a(n+1) = 4a(n)+2m.
  private Z mRow = Z.ONE;
  private Z mPosition = Z.ONE;

  @Override
  public Z next() {
    final Z res = mPosition;
    mPosition = mPosition.multiply(4).add(mRow.multiply2());
    mRow = mRow.multiply(4).add(1);
    return res;
  }
}
