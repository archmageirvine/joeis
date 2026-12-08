package irvine.oeis.a277;

import irvine.oeis.GaussianBinomialPolynomials;
import irvine.oeis.GaussianBinomialPolynomials.Statistic;
import irvine.oeis.LambdaSequence;

/**
 * A277218 Maximal coefficient among the polynomials in row n of the triangle of q-binomial coefficients.
 * @author Gregory Morse
 */
public class A277218 extends LambdaSequence {

  /** Construct the sequence. */
  public A277218() {
    this(new GaussianBinomialPolynomials());
  }

  private A277218(final GaussianBinomialPolynomials model) {
    super(0, n -> model.statistic(n, Statistic.MAXIMUM));
  }
}
