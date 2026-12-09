package irvine.oeis.a209;

import irvine.oeis.ColorOrbitBlockArray;

/**
 * A209848 T(n,k)=Number of (n+1)X(k+1) 0..3 arrays with every 2X2 subblock having one or two distinct values, and new values 0..3 introduced in row major order.
 * new values 0..3 introduced in row major order.
 * @author Gregory Morse
 */
public class A209848 extends ColorOrbitBlockArray {

  /** Construct the sequence. */
  public A209848() {
    super(4, false, 1, 2);
  }
}
