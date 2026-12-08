package irvine.oeis.a129;

import irvine.oeis.QFactorialPolynomials;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A129274 Triangle, read by rows, where T(n,k) is the coefficient of q^(nk+k) in the squared q-factorial of n+1.
 * @author Gregory Morse
 */
public class A129274 extends LambdaTriangle {

  /** Construct the sequence. */
  public A129274() {
    this(new QFactorialPolynomials(2));
  }

  private A129274(final QFactorialPolynomials model) {
    super(0, (n, k) -> model.coefficient(n + 1, (n + 1) * k));
  }
}
