package irvine.oeis.a306;

import irvine.oeis.triangle.GeneratingFunctionTriangle;

/**
 * A306210 T(n,k) = binomial(n + k, n) - binomial(n + floor(k/2), n) + 1, square array read by descending antidiagonals (n &gt;= 0, k &gt;= 0).
 * antidiagonals (n &gt;= 0, k &gt;= 0).
 * @author Gregory Morse
 */
public class A306210 extends GeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A306210() {
    super(0, "1,-1,-2,-1,2,1,1,0,-1,0,0,0,1,0,0", "1,-2,-3,0,5,3,2,0,-4,-1,-1,-3,0,1,0,0,1,1,0,0,0");
  }
}
