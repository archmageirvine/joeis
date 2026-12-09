package irvine.oeis.a145;

import irvine.oeis.triangle.LambdaTriangle;

/**
 * A145152 Triangle T(k,m), k&gt;= - 3, 1&lt;=m&lt;=k + 4, read by rows: T(k,m) is the coefficient of a_k(n - m) in the recursive evaluation of a_k(n), where a_k is the k - th column sequence of A145153.
 * the recursive evaluation of a_k(n), where a_k is the k - th column sequence of A145153.
 * @author Gregory Morse
 */
public class A145152 extends LambdaTriangle {

  /** Construct the sequence. */
  public A145152() {
    super(-3, -3, 1, BinomialPolynomialRows::recurrence);
  }
}
