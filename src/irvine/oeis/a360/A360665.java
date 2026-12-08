package irvine.oeis.a360;

import irvine.oeis.triangle.GeneratingFunctionTriangle;

/**
 * A360665 Square array T(n, k) = k*((2*n-1)*k+1)/2 read by rising antidiagonals.
 * @author Gregory Morse
 */
public class A360665 extends GeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A360665() {
    super(0, "0,0,0,0,1,-1,0,0,2,0", "1,-2,-3,1,6,3,0,-3,-6,-1,0,0,3,2,0,0,0,0,-1,0,0");
  }
}
