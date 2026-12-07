package irvine.oeis.a399;

import irvine.oeis.triangle.GeneratingFunctionTriangle;

/**
 * A399542 Array read by ascending antidiagonals: A(n,k) = n*k*(n^2 - k^2)/6, with n, k &gt;= 0.
 * @author Gregory Morse
 */
public class A399542 extends GeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A399542() {
    super(0, "0,0,0,0,0,0,0,1,-1,0,0,0,0,0,0,0,0,-1,1,0,0",
      "1,-4,-4,6,16,6,-4,-24,-24,-4,1,16,36,16,1,0,-4,-24,-24,-4,0,0,0,6,16,6,"
        + "0,0,0,0,0,-4,-4,0,0,0,0,0,0,0,1,0,0,0,0");
  }
}
