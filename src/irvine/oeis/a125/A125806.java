package irvine.oeis.a125;

import irvine.oeis.GaussianBinomialPolynomials;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A125806 Triangle of the sum of squared coefficients of q in the q-binomial coefficients, read by rows.
 * @author Gregory Morse
 */
public class A125806 extends LambdaTriangle {

  /** Construct the sequence. */
  public A125806() {
    super(0, new GaussianBinomialPolynomials()::squareSum);
  }
}
