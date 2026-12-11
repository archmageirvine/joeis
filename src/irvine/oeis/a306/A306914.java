package irvine.oeis.a306;

import irvine.oeis.triangle.RationalFunctionArray;

/**
 * A306914 Square array A(n,k), n &gt;= 0, k &gt;= 1, read by antidiagonals, where column k is the expansion of g.f. 1/((1-x)^k+x^k).
 * @author Gregory Morse
 */
public class A306914 extends RationalFunctionArray {

  /** Construct the sequence. */
  public A306914() {
    super(0, 0, 1, "1/((1-x)^K+x^K)");
  }
}
