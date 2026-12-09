package irvine.oeis.a128;

import irvine.oeis.GaussianBinomialPolynomials;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A128562 Triangle, read by rows, where T(n,k) is the coefficient of q^((n+1)*k) in the q-binomial coefficient [2*n+1, n] for n &gt;= k &gt;= 0.
 * [2*n+1, n] for n &gt;= k &gt;= 0.
 * @author Gregory Morse
 */
public class A128562 extends LambdaTriangle {

  /** Construct the sequence. */
  public A128562() {
    this(new GaussianBinomialPolynomials());
  }

  private A128562(final GaussianBinomialPolynomials model) {
    super(0, (n, k) -> model.slice(2 * n + 1, n, (n + 1) * k));
  }
}
