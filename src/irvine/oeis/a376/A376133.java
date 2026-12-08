package irvine.oeis.a376;

import irvine.oeis.triangle.GeneratingFunctionTriangle;

/**
 * A376133 Triangle T read by rows: T(n, 1) = (2*n*n - 4*n + 7 + (-1)^n) / 4 and T(n, k) = T(n, k-1) + (-1)^k * 2 * (n+1-k) for k &gt;= 2.
 * (n+1-k) for k &gt;= 2.
 * @author Gregory Morse
 */
public class A376133 extends GeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A376133() {
    super(0, "1,0,2,-1,-1,-3,2,0,0,2,0,-3,-1,-1,0,0,0,2,0,0,0,0,0,0,1,0,0,0",
      "1,-2,-2,0,4,0,2,0,0,2,-1,-4,0,-4,-1,0,2,0,0,2,0,0,0,0,4,0,0,0,0,0,0,-2,"
        + "-2,0,0,0,0,0,0,0,1,0,0,0,0");
    setOffset(1);
  }
}
