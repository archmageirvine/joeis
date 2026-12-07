package irvine.oeis.a376;

import irvine.oeis.triangle.GeneratingFunctionTriangle;

/**
 * A376182 Triangle T read by rows: T(n, k) = (2*n^2 + 4*n + 1 - (-1)^n) / 4 - (1 + (-1)^k) * (n - k) - k.
 * @author Gregory Morse
 */
public class A376182 extends GeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A376182() {
    super(0, "1,1,0,1,-2,1,-1,-4,-1,0,0,4,1,0,0,0,0,-3,0,0,0,0,0,0,2,0,0,0",
      "1,-2,-2,0,4,0,2,0,0,2,-1,-4,0,-4,-1,0,2,0,0,2,0,0,0,0,4,0,0,0,0,0,0,-2,"
        + "-2,0,0,0,0,0,0,0,1,0,0,0,0");
    setOffset(1);
  }
}
