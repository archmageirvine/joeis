package irvine.oeis.a210;

import irvine.oeis.ColorOrbitBlockArray;

/**
 * A210134 T(n,k)=Number of (n+1)X(k+1) 0..3 arrays with every 2X2 subblock having one, three or four distinct values, and new values 0..3 introduced in row major order.
 * values, and new values 0..3 introduced in row major order.
 * @author Gregory Morse
 */
public class A210134 extends ColorOrbitBlockArray {

  /** Construct the sequence. */
  public A210134() {
    super(4, false, 1, 3, 4);
  }
}
