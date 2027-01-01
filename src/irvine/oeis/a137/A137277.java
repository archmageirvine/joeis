package irvine.oeis.a137;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A137277 Triangle of the coefficients [x^k] P_n(x) of the polynomials P_n(x) = 1/n * sum(j=0..floor(n/2), (-1)^j * binomial(n,j) * (n-4*j) * x^(n-2*j) ).
 * @author Gregory Morse
 */
public class A137277 extends Triangle {

  /** Construct the sequence. */
  public A137277() {
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    final int j = (n - k) / 2;
    return ((n - k) & 1) == 0 ? Functions.BINOMIAL.z(n, j).multiply(n - 4L * j).multiply((j & 1) == 0 ? 1 : -1).divide(n) : Z.ZERO;
  }
}
