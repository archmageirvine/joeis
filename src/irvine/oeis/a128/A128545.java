package irvine.oeis.a128;

import irvine.oeis.GaussianBinomialPolynomials;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A128545 Triangle, read by rows, where T(n,k) is the coefficient of q^(n*k) in the q-binomial coefficient [2*n, n] for n &gt;= k &gt;= 0.
 * for n &gt;= k &gt;= 0.
 * @author Gregory Morse
 */
public class A128545 extends LambdaTriangle {

  /** Construct the sequence. */
  public A128545() {
    this(new GaussianBinomialPolynomials());
  }

  private A128545(final GaussianBinomialPolynomials model) {
    super(0, (n, k) -> model.slice(2 * n, n, n * k));
  }
}
