package irvine.oeis.a157;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A157603 Triangle read by rows: T(n,k) = 1 for k &lt; n/2, T(n,k)=A055248(n,k) otherwise.
 * @author Gregory Morse
 */
public class A157603 extends Triangle {

  /** Construct the sequence. */
  public A157603() {
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (2 * k < n) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int j = 0; j <= n - k; ++j) {
      sum = sum.add(Functions.BINOMIAL.z(n, j));
    }
    return sum;
  }
}
