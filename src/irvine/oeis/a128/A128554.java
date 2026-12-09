package irvine.oeis.a128;

import irvine.oeis.GaussianBinomialPolynomials;
import irvine.oeis.LambdaSequence;

/**
 * A128554 Column 4 of triangle A128545; a(n) is the coefficient of q^(4n+16) in the central q-binomial coefficient [2n+8,n+4].
 * [2n+8,n+4].
 * @author Gregory Morse
 */
public class A128554 extends LambdaSequence {

  /** Construct the sequence. */
  public A128554() {
    this(new GaussianBinomialPolynomials());
  }

  private A128554(final GaussianBinomialPolynomials model) {
    super(0, n -> {
      final int m = Math.toIntExact(n) + 4;
      return model.slice(2 * m, m, 4 * m);
    });
  }
}
