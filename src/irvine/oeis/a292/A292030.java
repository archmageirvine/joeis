package irvine.oeis.a292;

import irvine.oeis.triangle.GeneratingFunctionTriangle;

/**
 * A292030 Table read by ascending antidiagonals: T(n,k) = A000045(k+1)*n + A000045(k).
 * @author Gregory Morse
 */
public class A292030 extends GeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A292030() {
    super(0, "0,1,1,0,-1,0", "1,-2,-1,1,2,-1,0,-1,2,0,0,0,-1,0,0");
  }
}
