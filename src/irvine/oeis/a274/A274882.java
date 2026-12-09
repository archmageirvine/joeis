package irvine.oeis.a274;

import irvine.oeis.GaussianBinomialPolynomials;
import irvine.oeis.LambdaSequence;

/**
 * A274882 a(n) is the largest coefficient of q-binomial(2*n, n) / q-binomial(n+1, 1), which are the q-Catalan polynomials.
 * polynomials.
 * @author Gregory Morse
 */
public class A274882 extends LambdaSequence {

  /** Construct the sequence. */
  public A274882() {
    super(0, GaussianBinomialPolynomials::catalanMaximum);
  }
}
