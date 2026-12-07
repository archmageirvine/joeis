package irvine.oeis.a356;

import irvine.oeis.triangle.GeneratingFunctionTriangle;

/**
 * A356754 Triangle read by rows: T(n,k) = ((n-1)*(n+2))/2 + 2*k.
 * @author Gregory Morse
 */
public class A356754 extends GeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A356754() {
    super(0, "2,-2,0,1,-3,-1,0,1,3,0,0,0,-1,0,0", "1,-3,-3,3,9,3,-1,-9,-9,-1,0,3,9,3,0,0,0,-3,-3,0,0,0,0,0,1,0,0,0");
    setOffset(1);
  }
}
