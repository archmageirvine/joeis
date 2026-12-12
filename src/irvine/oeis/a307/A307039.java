package irvine.oeis.a307;

import irvine.oeis.triangle.RationalFunctionArray;

/**
 * A307039 Square array A(n,k), n &gt;= 0, k &gt;= 1, read by antidiagonals, where column k is the expansion of g.f. ((1-x)^(k-1))/((1-x)^k+x^k).
 * @author Gregory Morse
 */
public class A307039 extends RationalFunctionArray {

  /** Construct the sequence. */
  public A307039() {
    super(0, 0, 1, "((1-x)^(K-1))/((1-x)^K+x^K)");
  }
}
