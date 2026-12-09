package irvine.oeis.a209;

import irvine.oeis.ColorOrbitBlockArray;

/**
 * A209969 T(n,k)=Number of (n+1)X(k+1) 0..3 arrays containing all values 0..3 with every 2X2 subblock having one or two distinct values, and new values 0..3 introduced in row major order.
 * two distinct values, and new values 0..3 introduced in row major order.
 * @author Gregory Morse
 */
public class A209969 extends ColorOrbitBlockArray {

  /** Construct the sequence. */
  public A209969() {
    super(4, true, 1, 2);
  }
}
