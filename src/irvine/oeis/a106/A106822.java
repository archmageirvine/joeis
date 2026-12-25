package irvine.oeis.a106;

import irvine.math.polynomial.Polynomial;
import irvine.oeis.GaussianBinomialPolynomials;
import irvine.oeis.triangle.FinitePolynomialRows;

/**
 * A106822 Triangle read by rows: g.f. for row r is Product_{i=1..r-2} (x^i-x^(r+1))/(1-x^i).
 * @author Gregory Morse
 */
public class A106822 extends FinitePolynomialRows {

  /** Construct the sequence. */
  public A106822() {
    super(0, 0, n -> n < 2 ? RING.one() : Polynomial.create(GaussianBinomialPolynomials.polynomial(n + 1, 2, Integer.MAX_VALUE)).shift(Math.toIntExact(n * (n - 1L) / 2)));
  }
}
