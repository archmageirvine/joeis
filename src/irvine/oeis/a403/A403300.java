package irvine.oeis.a403;

import irvine.math.z.Z;

/**
 * A403300 Number of unordered pairs of distinct subsets of a set of 3*n labeled elements, n each of weights -1, 0 and 1, having equal cardinalities and equal sums of weights.
 * @author Gregory Morse
 */
public class A403300 extends A403301 {

  private Z mDiagonal = Z.ONE;

  @Override
  public Z next() {
    final Z res = super.next().subtract(mDiagonal).divide2();
    mDiagonal = mDiagonal.shiftLeft(3);
    return res;
  }
}
