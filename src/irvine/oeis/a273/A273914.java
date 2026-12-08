package irvine.oeis.a273;

import irvine.oeis.triangle.GeneratingFunctionTriangle;

/**
 * A273914 Array A by antidiagonals going up: A(n, m) is the number of (0, 1)-strings with n 0's and m 1's that do not contain 10101101 or 1110101 as substrings.
 * not contain 10101101 or 1110101 as substrings.
 * @author Gregory Morse
 */
public class A273914 extends GeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A273914() {
    super(0,
      "1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1,0,0,0,0,0,0,1,0,0,0,0,0,0,1,0,0,"
        + "0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,-1,0,0,0",
      "1,-1,-1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1,0,0,0,0,0,-1,0,0,0,0,0,0,0,0,0,"
        + "0,0,0,0,0,0,-1,0,0,0,0,0,0,0,0,0,0,-1,0,0,0,0,0,0,0,0,0,1,0,0,0,0");
  }
}
