package irvine.oeis.a209;

import irvine.oeis.ColorOrbitBlockArray;

/**
 * A209829 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays with every 2X2 subblock having one or two distinct values, and new values 0..2 introduced in row major order.
 * new values 0..2 introduced in row major order.
 * @author Gregory Morse
 */
public class A209829 extends ColorOrbitBlockArray {

  /** Construct the sequence. */
  public A209829() {
    super(3, false, 1, 2);
  }
}
