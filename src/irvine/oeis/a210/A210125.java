package irvine.oeis.a210;

import irvine.oeis.ColorOrbitBlockArray;

/**
 * A210125 T(n,k)=Number of (n+1)X(k+1) 0..3 arrays with every 2X2 subblock having two or four distinct values, and new values 0..3 introduced in row major order.
 * new values 0..3 introduced in row major order.
 * @author Gregory Morse
 */
public class A210125 extends ColorOrbitBlockArray {

  /** Construct the sequence. */
  public A210125() {
    super(4, false, 2, 4);
  }
}
