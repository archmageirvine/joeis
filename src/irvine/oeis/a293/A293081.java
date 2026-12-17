package irvine.oeis.a293;

import irvine.oeis.array.BinaryBoundary;

/**
 * A293081 Number of n X 2 0..1 arrays with the number of 1's horizontally or antidiagonally adjacent to some 0 two less than the number of 0's adjacent to some 1.
 * @author Gregory Morse
 */
public class A293081 extends BinaryBoundary {

  /** Construct the sequence. */
  public A293081() {
    super(2, 2, true, false, false, true);
  }
}
