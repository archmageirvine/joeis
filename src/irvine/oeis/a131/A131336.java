package irvine.oeis.a131;

import irvine.oeis.triangle.GeneratingFunctionTriangle;

/**
 * A131336 Triangle read by rows: A131334 * A000012 as infinite lower triangular matrices.
 * @author Gregory Morse
 */
public class A131336 extends GeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A131336() {
    super(0, "1,0,1,-1,0,0", "1,-1,0,-2,0,-1,1,0,0,0,1,0,2,0,0,0,0,1,0,0,0");
    setOffset(1);
  }
}
