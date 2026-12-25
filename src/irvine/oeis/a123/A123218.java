package irvine.oeis.a123;

import irvine.math.polynomial.Polynomial;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.FinitePolynomialRows;

/**
 * A123218 Irregular triangle formed by coefficients of polynomials defined by  P(n,k,x) = f(n,k)*(2*x)^k*(1 - x^2)^(n - k), where f(n, k) = (-1)^floor((k + 1)/2)* binomial(n - floor((k + 1)/2), floor(k/2)).
 * @author Gregory Morse
 */
public class A123218 extends FinitePolynomialRows {

  /** Construct the sequence. */
  public A123218() {
    super(1, 0, n -> sum(0, n, k -> RING.multiply(power(Polynomial.create(1, 0, -1), n - k),
      Z.NEG_ONE.pow((k + 1) / 2).multiply(Binomial.binomial(n - (k + 1) / 2, k / 2)).shiftLeft(k)).shift(k)));
  }
}
