package irvine.oeis.a307;

import irvine.oeis.triangle.RationalFunctionArray;

/**
 * A307394 Square array A(n,k), n &gt;= 0, k &gt;= 1, read by antidiagonals, where column k is the expansion of g.f. ((1-x)^(k-4))/((1-x)^k+x^k).
 * @author Gregory Morse
 */
public class A307394 extends RationalFunctionArray {

  /** Construct the sequence. */
  public A307394() {
    super(0, 0, 1, "((1-x)^(K-4))/((1-x)^K+x^K)");
  }
}
