package irvine.oeis.a191;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A191493 Binomial row sums of triangle A191490.
 * @author Gregory Morse
 */
public class A191493 extends Sequence0 {

  private final A191490 mTriangle = new A191490();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (int k = 0; k <= mN; ++k) {
      sum = sum.add(mTriangle.next().multiply(Functions.BINOMIAL.z(mN, k)));
    }
    return sum;
  }
}
