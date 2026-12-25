package irvine.oeis.a162;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaTable;

/**
 * A162515 Triangle of coefficients of polynomials defined by Binet form: P(n,x) = (U^n - L^n)/d, where U = (x + d)/2, L = (x - d)/2, d = sqrt(x^2 + 4).
 * @author Gregory Morse
 */
public class A162515 extends BoundedLambdaTable {

  /** Construct the sequence. */
  public A162515() {
    super(0, 0, 1, 0, n -> Math.max(0, n - 1),
      (n, k) -> n == 0 || (k & 1) == 1 ? Z.ZERO : Binomial.binomial(n - 1L - k / 2, k / 2));
  }
}
