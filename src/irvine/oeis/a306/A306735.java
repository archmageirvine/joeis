package irvine.oeis.a306;

import irvine.oeis.triangle.RationalFunctionArray;

/**
 * A306735 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of g.f. ((k+1-x)*(1-x)^(k-1))/((1-x)^k-x^(k+1)).
 * @author Gregory Morse
 */
public class A306735 extends RationalFunctionArray {

  /** Construct the sequence. */
  public A306735() {
    super(0, 0, 0, "((K+1-x)*(1-x)^(K-1))/((1-x)^K-x^(K+1))");
  }
}
