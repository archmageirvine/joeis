package irvine.oeis.a323;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A323180 Row sums of A323179.
 * @author Gregory Morse
 */
public class A323180 extends Sequence0 {
  private final A323179 mCells = new A323179();
  private int mWidth = 1;

  @Override
  public Z next() {
    Z sum = Z.ZERO;
    for (int k = 0; k < mWidth; ++k) {
      sum = sum.add(mCells.next());
    }
    mWidth += 2;
    return sum;
  }
}
