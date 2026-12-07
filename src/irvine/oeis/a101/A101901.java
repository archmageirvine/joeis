package irvine.oeis.a101;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A101901 Absolute row sums of triangular matrix A101897, in which column k equals column 0 of A101897^k and where the n-th row sums are zero for n&gt;0.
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
