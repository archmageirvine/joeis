package irvine.oeis.a277;

import irvine.oeis.GaussianBinomialPolynomials;
import irvine.oeis.GaussianBinomialPolynomials.Statistic;
import irvine.oeis.LambdaSequence;

/**
 * A277346 Maximal coefficient among squares of the polynomials in row n of the triangle of q-binomial coefficients.
 * @author Gregory Morse
 */
public class A277346 extends LambdaSequence {

  /** Construct the sequence. */
  public A277346() {
    this(new GaussianBinomialPolynomials());
  }

  private A277346(final GaussianBinomialPolynomials model) {
    super(0, n -> model.statistic(n, Statistic.MAXIMUM_SQUARE));
  }
}
