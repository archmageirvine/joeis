package irvine.oeis.a145;

import irvine.oeis.triangle.LambdaTriangle;

/**
 * A145142 Triangle T(n,k), n&gt;=1, 0&lt;=k&lt;=n-1, read by rows: T(n,k)/(n-1)! is the coefficient of x^k in polynomial p_n for the n-th row sequence of A145153.
 * polynomial p_n for the n-th row sequence of A145153.
 * @author Gregory Morse
 */
public class A145142 extends LambdaTriangle {

  /** Construct the sequence. */
  public A145142() {
    super(1, 0, 0, new BinomialPolynomialRows()::scaledCoefficient);
  }
}
