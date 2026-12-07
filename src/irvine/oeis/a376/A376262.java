package irvine.oeis.a376;

import irvine.oeis.triangle.GeneratingFunctionTriangle;

/**
 * A376262 Triangle T read by rows: T(n, k) = (n^2 - 4*n - (-1)^n * (n - 4)) / 2 + 4*k - (-1)^n * (1 + (-1)^k).
 * @author Gregory Morse
 */
public class A376262 extends GeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A376262() {
    super(0,
      "1,2,4,-3,1,3,-2,-9,-5,-4,6,3,1,3,0,0,1,1,5,-1,0,0,0,-8,-7,-2,0,0,0,0,0,"
        + "3,5,0,0,0,0,0,0,0,2,0,0,0,0",
      "1,-1,-1,-2,1,-2,2,2,2,2,1,-2,4,-2,1,-1,-1,-4,-4,-1,-1,0,1,-2,4,-2,1,0,"
        + "0,0,2,2,2,2,0,0,0,0,0,-2,1,-2,0,0,0,0,0,0,0,-1,-1,0,0,0,0,0,0,0,0,0,1,"
        + "0,0,0,0,0");
    setOffset(1);
  }
}
