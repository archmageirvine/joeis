package irvine.oeis.a099;

import irvine.oeis.triangle.GeneratingFunctionTriangle;

/**
 * A099172 Array T(m, n) read by antidiagonals: number of binary strings with m 1's and n 0's without zigzags.
 * @author Gregory Morse
 */
public class A099172 extends GeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A099172() {
    super(0, "1,0,0,0,1,0,0,0,0,0,0,0,1,0,0", "1,-1,-1,0,1,0,0,0,0,0,0,0,-1,0,0");
  }
}
