package irvine.oeis.a210;

import irvine.oeis.ColorOrbitBlockArray;

/**
 * A210095 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays containing all values 0..2 with every 2X2 subblock having one or two distinct values, and new values 0..2 introduced in row major order.
 * two distinct values, and new values 0..2 introduced in row major order.
 * @author Gregory Morse
 */
public class A210095 extends ColorOrbitBlockArray {

  /** Construct the sequence. */
  public A210095() {
    super(3, true, 1, 2);
  }
}
