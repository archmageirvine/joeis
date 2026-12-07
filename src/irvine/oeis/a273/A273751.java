package irvine.oeis.a273;

import irvine.oeis.triangle.GeneratingFunctionTriangle;

/**
 * A273751 Triangle of the natural numbers written by decreasing antidiagonals.
 * @author Gregory Morse
 */
public class A273751 extends GeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A273751() {
    super(0, "1,0,0,0,-1,1,0,-2,-1,0,0,1,0,0,0,0,0,1,0,0,0",
      "1,-2,-3,0,6,3,2,0,-6,-1,-1,-6,0,2,0,0,3,6,0,0,0,0,0,-3,-2,0,0,0,0,0,0,"
        + "1,0,0,0,0");
    setOffset(1);
  }
}
