package irvine.oeis.a128;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A128047 Triangle read by rows: product of the lower triangular Pascal matrix A007318 and A128046, in that order.
 * @author Gregory Morse
 */
public class A128047 extends Triangle {

  /** Construct the sequence. */
  public A128047() {
    super(0);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return Binomial.binomial(n, k).multiply(2L * k + 1)
      .subtract(Binomial.binomial(n, k + 1).multiply(2L * k + 3));
  }
}
