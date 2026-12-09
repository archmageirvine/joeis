package irvine.oeis.a209;

import irvine.oeis.ColorOrbitBlockArray;

/**
 * A209814 T(n,k)=Number of (n+1)X(k+1) 0..3 arrays with every 2X2 subblock having two distinct values, and new values 0..3 introduced in row major order.
 * values 0..3 introduced in row major order.
 * @author Gregory Morse
 */
public class A209814 extends ColorOrbitBlockArray {

  /** Construct the sequence. */
  public A209814() {
    super(4, false, 2);
  }
}
