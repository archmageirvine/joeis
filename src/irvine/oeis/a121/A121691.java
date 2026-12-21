package irvine.oeis.a121;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A121691 Number of deco polyominoes of area n. A deco polyomino is a directed column-convex polyomino in which the height, measured along the diagonal, is attained only in the last column.
 * @author Gregory Morse
 */
public class A121691 extends Sequence1 {

  private final A121552 mArea = new A121552();
  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (int h = 1; h <= mN; ++h) {
      sum = sum.add(mArea.a(h, mN));
    }
    return sum;
  }
}
