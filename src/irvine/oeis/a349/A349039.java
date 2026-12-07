package irvine.oeis.a349;

import irvine.oeis.triangle.GeneratingFunctionTriangle;

/**
 * A349039 Square array T(n, k) read by antidiagonals, n, k &gt;= 0; T(n, k) = n^2 - n*k + k^2.
 * @author Gregory Morse
 */
public class A349039 extends GeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A349039() {
    super(0, "0,1,1,1,-5,1,0,0,0,0,0,0,1,0,0", "1,-3,-3,3,9,3,-1,-9,-9,-1,0,3,9,3,0,0,0,-3,-3,0,0,0,0,0,1,0,0,0");
  }
}
