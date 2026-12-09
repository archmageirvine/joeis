package irvine.oeis.a210;

import irvine.oeis.ColorOrbitBlockArray;

/**
 * A210183 T(n,k)=Number of (n+1)X(k+1) 0..3 arrays containing all values 0..3 with every 2X2 subblock having three or four distinct values, and new values 0..3 introduced in row major order.
 * or four distinct values, and new values 0..3 introduced in row major order.
 * @author Gregory Morse
 */
public class A210183 extends ColorOrbitBlockArray {

  /** Construct the sequence. */
  public A210183() {
    super(4, true, 3, 4);
  }
}
