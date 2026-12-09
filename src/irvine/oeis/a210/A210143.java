package irvine.oeis.a210;

import irvine.oeis.ColorOrbitBlockArray;

/**
 * A210143 T(n,k)=Number of (n+1)X(k+1) 0..3 arrays containing all values 0..3 with every 2X2 subblock having one, two or four distinct values, and new values 0..3 introduced in row major order.
 * two or four distinct values, and new values 0..3 introduced in row major order.
 * @author Gregory Morse
 */
public class A210143 extends ColorOrbitBlockArray {

  /** Construct the sequence. */
  public A210143() {
    super(4, true, 1, 2, 4);
  }
}
