package irvine.oeis.a293;

import irvine.oeis.array.BinaryBoundary;

/**
 * A293095 Number of n X 3 0..1 arrays with the number of 1's horizontally, diagonally or antidiagonally adjacent to some 0 two less than the number of 0's adjacent to some 1.
 * @author Gregory Morse
 */
public class A293095 extends BinaryBoundary {

  /** Construct the sequence. */
  public A293095() {
    super(3, 2, true, false, true, true);
  }
}
