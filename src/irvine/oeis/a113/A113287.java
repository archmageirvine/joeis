package irvine.oeis.a113;

import irvine.oeis.triangle.GeneratingFunctionTriangle;

/**
 * A113287 Triangle T, read by rows, where row n of T equals row n of matrix (n+1)-th power of triangle A112555.
 * @author Gregory Morse
 */
public class A113287 extends GeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A113287() {
    super(0, "1,4,0,2,-4,-2,0,-3,-2,0,0,0,1,2,1", "1,2,-1,1,-4,-2,0,-3,0,2,0,0,3,4,1,0,0,0,-1,-2,-1");
  }
}
