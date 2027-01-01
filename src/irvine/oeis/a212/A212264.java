package irvine.oeis.a212;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a096.A096815;

/**
 * A212264 Diagonal sums of triangle A096815.
 * @author Gregory Morse
 */
public class A212264 extends Sequence0 {

  private final A096815 mTriangle = new A096815();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (int k = 0; k <= mN / 2; ++k) {
      sum = sum.add(mTriangle.get(mN - k, k));
    }
    return sum;
  }
}
