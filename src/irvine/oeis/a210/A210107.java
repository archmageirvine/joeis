package irvine.oeis.a210;

import irvine.oeis.ColorOrbitBlockArray;

/**
 * A210107 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays with every 2X2 subblock having one or three distinct values, and new values 0..2 introduced in row major order.
 * new values 0..2 introduced in row major order.
 * @author Gregory Morse
 */
public class A210107 extends ColorOrbitBlockArray {

  /** Construct the sequence. */
  public A210107() {
    super(3, false, 1, 3);
  }
}
