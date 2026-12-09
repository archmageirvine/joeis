package irvine.oeis.a210;

import irvine.oeis.ColorOrbitBlockArray;

/**
 * A210086 T(n,k)=Number of (n+1)X(k+1) 0..3 arrays containing all values 0..3 with every 2X2 subblock having one, three or four distinct values, and new values 0..3 introduced in row major order.
 * three or four distinct values, and new values 0..3 introduced in row major order.
 * @author Gregory Morse
 */
public class A210086 extends ColorOrbitBlockArray {

  /** Construct the sequence. */
  public A210086() {
    super(4, true, 1, 3, 4);
  }
}
