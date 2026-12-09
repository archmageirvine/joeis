package irvine.oeis.a210;

import irvine.oeis.ColorOrbitBlockArray;

/**
 * A210413 T(n,k) = Number of (n+1) X (k+1) 0..3 arrays with every 2 X 2 subblock having three or four distinct values, and new values 0..3 introduced in row major order.
 * values, and new values 0..3 introduced in row major order.
 * @author Gregory Morse
 */
public class A210413 extends ColorOrbitBlockArray {

  /** Construct the sequence. */
  public A210413() {
    super(4, false, 3, 4);
  }
}
