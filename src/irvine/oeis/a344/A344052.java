package irvine.oeis.a344;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A344052 a(n) = Sum_{k=0..n} (-1)^(n-k)*binomial(n, k)*E1(n, k).
 * @author Gregory Morse
 */
public class A344052 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (int k = 0; k <= mN; ++k) {
      sum = Functions.BINOMIAL.z(mN, k).multiply(Functions.EULERIAN1.z(mN, k)).subtract(sum);
    }
    return sum;
  }
}
