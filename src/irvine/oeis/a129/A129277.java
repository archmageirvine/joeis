package irvine.oeis.a129;

import irvine.oeis.LambdaSequence;
import irvine.oeis.QFactorialPolynomials;

/**
 * A129277 Column 1 of triangle A129276; a(n) is the coefficient of q^n in the squared q-factorial of n+1.
 * @author Gregory Morse
 */
public class A129277 extends LambdaSequence {

  /** Construct the sequence. */
  public A129277() {
    this(new QFactorialPolynomials(2));
  }

  private A129277(final QFactorialPolynomials model) {
    super(0, n -> {
      final int m = Math.toIntExact(n);
      return model.coefficient(m + 1, m);
    });
  }
}
