package irvine.oeis.a210;

import irvine.oeis.ColorOrbitBlockArray;

/**
 * A210012 T(n,k) is the number of (n+1) X (k+1) 0..2 arrays containing all values 0..2 with every 2 X 2 subblock having two or three distinct values, and new values 0..2 introduced in row major order.
 * having two or three distinct values, and new values 0..2 introduced in row major order.
 * @author Gregory Morse
 */
public class A210012 extends ColorOrbitBlockArray {

  /** Construct the sequence. */
  public A210012() {
    super(3, true, 2, 3);
  }
}
