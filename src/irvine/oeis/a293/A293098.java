package irvine.oeis.a293;

import irvine.oeis.array.BinaryBoundary;

/**
 * A293098 Number of n X 6 0..1 arrays with the number of 1's horizontally, diagonally or antidiagonally adjacent to some 0 two less than the number of 0's adjacent to some 1.
 * @author Gregory Morse
 */
public class A293098 extends BinaryBoundary {

  /** Construct the sequence. */
  public A293098() {
    super(6, 2, true, false, true, true);
  }
}
