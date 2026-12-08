package irvine.oeis.a127;

import irvine.oeis.LambdaSequence;
import irvine.oeis.QFactorialPolynomials;

/**
 * A127728 Sum of squared coefficients of q in the q-factorials.
 * @author Gregory Morse
 */
public class A127728 extends LambdaSequence {

  /** Construct the sequence. */
  public A127728() {
    this(new QFactorialPolynomials(1));
  }

  private A127728(final QFactorialPolynomials model) {
    super(0, n -> model.moment(n, 2));
  }
}
