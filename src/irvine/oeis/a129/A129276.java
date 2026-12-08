package irvine.oeis.a129;

import irvine.oeis.QFactorialPolynomials;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A129276 Triangle, read by rows, where T(n,k) is the coefficient of q^(nk-k) in the squared q-factorial of n.
 * @author Gregory Morse
 */
public class A129276 extends LambdaTriangle {

  /** Construct the sequence. */
  public A129276() {
    this(new QFactorialPolynomials(2));
  }

  private A129276(final QFactorialPolynomials model) {
    super(0, (n, k) -> model.coefficient(n, (n - 1) * k));
  }
}
