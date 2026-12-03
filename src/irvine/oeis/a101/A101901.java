package irvine.oeis.a101;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A101901 Row sums of the entrywise absolute values of triangle A101897.
 * @author Gregory Morse
 */
public class A101901 extends Sequence0 {

  private final A101897 mTriangle = new A101897();
  private int mN = -1;

  @Override
  public Z next() {
    Z sum = Z.ZERO;
    ++mN;
    for (int k = 0; k <= mN; ++k) {
      sum = sum.add(mTriangle.next().abs());
    }
    return sum;
  }
}
