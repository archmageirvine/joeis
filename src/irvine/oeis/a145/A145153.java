package irvine.oeis.a145;

import irvine.oeis.triangle.LambdaArray;

/**
 * A145153 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where sequence a_k of column k is the expansion of x/((1 - x - x^4)*(1 - x)^(k - 1)).
 * expansion of x/((1 - x - x^4)*(1 - x)^(k - 1)).
 * @author Gregory Morse
 */
public class A145153 extends LambdaArray {

  /** Construct the sequence. */
  public A145153() {
    super(0, 0, 0, -1, new BinomialPolynomialRows()::coefficient);
  }
}
