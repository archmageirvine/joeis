package irvine.oeis.a380;

import irvine.oeis.LambdaSequence;
import irvine.oeis.QFactorialPolynomials;

/**
 * A380275 Sum of the fourth powers of the coefficients of q in the q-factorials.
 * @author Gregory Morse
 */
public class A380275 extends LambdaSequence {

  /** Construct the sequence. */
  public A380275() {
    this(new QFactorialPolynomials(1));
  }

  private A380275(final QFactorialPolynomials model) {
    super(0, n -> model.moment(n, 4));
  }
}
