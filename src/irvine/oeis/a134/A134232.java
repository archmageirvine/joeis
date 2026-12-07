package irvine.oeis.a134;

import irvine.oeis.triangle.GeneratingFunctionTriangle;

/**
 * A134232 A007318 * M, where M = triangle in which row n consists of n-1 zeros followed by 2n-1, n+1.
 * @author Gregory Morse
 */
public class A134232 extends GeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A134232() {
    super(0, "1,-1,0,0,1,0", "1,-3,-2,3,4,1,-1,-2,-1,0");
  }
}
