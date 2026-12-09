package irvine.oeis.a210;

import irvine.oeis.ColorOrbitBlockArray;

/**
 * A210174 T(n,k)=Number of (n+1)X(k+1) 0..3 arrays containing all values 0..3 with every 2X2 subblock having two or four distinct values, and new values 0..3 introduced in row major order.
 * four distinct values, and new values 0..3 introduced in row major order.
 * @author Gregory Morse
 */
public class A210174 extends ColorOrbitBlockArray {

  /** Construct the sequence. */
  public A210174() {
    super(4, true, 2, 4);
  }
}
