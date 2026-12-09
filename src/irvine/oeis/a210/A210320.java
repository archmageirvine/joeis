package irvine.oeis.a210;

import irvine.oeis.ColorOrbitBlockArray;

/**
 * A210320 T(n,k)=Number of (n+1)X(k+1) 0..3 arrays containing all values 0..3 with every 2X2 subblock having two or three distinct values, and new values 0..3 introduced in row major order.
 * three distinct values, and new values 0..3 introduced in row major order.
 * @author Gregory Morse
 */
public class A210320 extends ColorOrbitBlockArray {

  /** Construct the sequence. */
  public A210320() {
    super(4, true, 2, 3);
  }
}
