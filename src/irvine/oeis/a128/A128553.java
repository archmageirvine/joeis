package irvine.oeis.a128;

import irvine.oeis.GaussianBinomialPolynomials;
import irvine.oeis.LambdaSequence;

/**
 * A128553 Column 3 of triangle A128545; a(n) is the coefficient of q^(3n+9) in the central q-binomial coefficient [2n+6,n+3].
 * [2n+6,n+3].
 * @author Gregory Morse
 */
public class A128553 extends LambdaSequence {

  /** Construct the sequence. */
  public A128553() {
    this(new GaussianBinomialPolynomials());
  }

  private A128553(final GaussianBinomialPolynomials model) {
    super(0, n -> {
      final int m = Math.toIntExact(n) + 3;
      return model.slice(2 * m, m, 3 * m);
    });
  }
}
