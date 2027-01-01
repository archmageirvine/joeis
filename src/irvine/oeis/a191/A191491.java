package irvine.oeis.a191;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A191491 Diagonal sums of triangle A191490.
 * @author Gregory Morse
 */
public class A191491 extends Sequence0 {

  private final A191490 mTriangle = new A191490();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    // Generate the new row before consulting the cached diagonals.
    for (int k = 0; k <= mN; ++k) {
      mTriangle.next();
    }
    Z sum = Z.ZERO;
    for (int k = 0; k <= mN / 2; ++k) {
      sum = sum.add(mTriangle.get(mN - k, k));
    }
    return sum;
  }
}
