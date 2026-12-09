package irvine.oeis.a210;

import irvine.oeis.ColorOrbitBlockArray;

/**
 * A210052 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays containing all values 0..2 with every 2X2 subblock having two distinct values, and new values 0..2 introduced in row major order.
 * distinct values, and new values 0..2 introduced in row major order.
 * @author Gregory Morse
 */
public class A210052 extends ColorOrbitBlockArray {

  /** Construct the sequence. */
  public A210052() {
    super(3, true, 2);
  }
}
