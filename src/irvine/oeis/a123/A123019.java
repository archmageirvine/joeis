package irvine.oeis.a123;

import irvine.math.polynomial.Polynomial;
import irvine.math.z.Binomial;
import irvine.oeis.triangle.FinitePolynomialRows;

/**
 * A123019 Triangle of coefficients of (1 - x)^n*b(x/(1 - x),n), where b(x,n) is the Morgan-Voyce polynomial related to A085478.
 * @author Gregory Morse
 */
public class A123019 extends FinitePolynomialRows {

  /** Construct the sequence. */
  public A123019() {
    super(0, 0, n -> sum(0, n, k -> RING.multiply(power(Polynomial.create(1, -1), n - k), Binomial.binomial((long) n + k, n - k)).shift(k)));
  }
}
