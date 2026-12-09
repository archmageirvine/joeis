package irvine.oeis.a210;

import irvine.oeis.ColorOrbitBlockArray;

/**
 * A210061 T(n,k)=Number of (n+1)X(k+1) 0..3 arrays with every 2X2 subblock having one, two or four distinct values, and new values 0..3 introduced in row major order.
 * and new values 0..3 introduced in row major order.
 * @author Gregory Morse
 */
public class A210061 extends ColorOrbitBlockArray {

  /** Construct the sequence. */
  public A210061() {
    super(4, false, 1, 2, 4);
  }
}
