package irvine.oeis.a129;

import irvine.oeis.LambdaSequence;
import irvine.oeis.QFactorialPolynomials;

/**
 * A129275 Column 1 of triangle A129274; a(n) is the coefficient of q^(n+2) in the squared q-factorial of n+2.
 * @author Gregory Morse
 */
public class A129275 extends LambdaSequence {

  /** Construct the sequence. */
  public A129275() {
    this(new QFactorialPolynomials(2));
  }

  private A129275(final QFactorialPolynomials model) {
    super(0, n -> {
      final int m = Math.toIntExact(n);
      return model.coefficient(m + 2, m + 2);
    });
  }
}
