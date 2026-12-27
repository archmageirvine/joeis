package irvine.oeis.a120;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A120110 Diagonal sums of number triangle A120108.
 * @author Gregory Morse
 */
public class A120110 extends Sequence0 {

  private final A120108 mTriangle = new A120108();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (int k = 0; k <= mN / 2; ++k) {
      sum = sum.add(mTriangle.triangleElement(mN - k, k));
    }
    return sum;
  }
}
