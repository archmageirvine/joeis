package irvine.oeis.a277;

import irvine.oeis.GaussianBinomialPolynomials;
import irvine.oeis.GaussianBinomialPolynomials.Statistic;
import irvine.oeis.LambdaSequence;

/**
 * A277271 Second largest coefficient among the polynomials in row n of the triangle of q-binomial coefficients.
 * @author Gregory Morse
 */
public class A277271 extends LambdaSequence {

  /** Construct the sequence. */
  public A277271() {
    this(new GaussianBinomialPolynomials());
  }

  private A277271(final GaussianBinomialPolynomials model) {
    super(4, n -> model.statistic(n, Statistic.SECOND_DISTINCT));
  }
}
