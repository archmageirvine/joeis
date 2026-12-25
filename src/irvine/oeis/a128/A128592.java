package irvine.oeis.a128;

import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.FinitePolynomialRows;

/**
 * A128592 Triangle, read by rows, of coefficients of q^(nk+k) in the q-analog of the odd double factorials: T(n,k) = [q^(nk+k)] Product_{j=1..n+1} (1-q^(2j-1))/(1-q) for n&gt;0, with T(0,0)=1.
 * @author Gregory Morse
 */
public class A128592 extends FinitePolynomialRows {

  static Polynomial<Z> sample(final int n, final boolean odd) {
    final Polynomial<Z> p = product(1, n, k -> geometric(2 * k - (odd ? 1 : 0)));
    final Z[] coefficients = new Z[n + (odd ? 0 : 1)];
    for (int k = 0; k < coefficients.length; ++k) {
      coefficients[k] = p.coeff(Math.multiplyExact(n, k));
    }
    return Polynomial.create(coefficients);
  }

  /** Construct the sequence. */
  public A128592() {
    super(0, 0, n -> sample(n + 1, true));
  }
}
