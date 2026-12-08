package irvine.oeis.a129;

import irvine.oeis.LambdaSequence;
import irvine.oeis.QFactorialPolynomials;

/**
 * A129278 Column 2 of triangle A129276; a(n) is the coefficient of q^(2n+2) in the squared q-factorial of n+2.
 * @author Gregory Morse
 */
public class A129278 extends LambdaSequence {

  /** Construct the sequence. */
  public A129278() {
    this(new QFactorialPolynomials(2));
  }

  private A129278(final QFactorialPolynomials model) {
    super(0, n -> {
      final int m = Math.toIntExact(n);
      return model.coefficient(m + 2, 2 * m + 2);
    });
  }
}
