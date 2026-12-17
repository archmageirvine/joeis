package irvine.oeis.a293;

import irvine.oeis.array.BinaryBoundary;

/**
 * A293085 Number of n X 6 0..1 arrays with the number of 1's horizontally or antidiagonally adjacent to some 0 two less than the number of 0's adjacent to some 1.
 * @author Gregory Morse
 */
public class A293085 extends BinaryBoundary {

  /** Construct the sequence. */
  public A293085() {
    super(6, 2, true, false, false, true);
  }
}
