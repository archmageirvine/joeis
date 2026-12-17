package irvine.oeis.a293;

import irvine.oeis.array.BinaryBoundary;

/**
 * A293083 Number of n X 4 0..1 arrays with the number of 1's horizontally or antidiagonally adjacent to some 0 two less than the number of 0's adjacent to some 1.
 * @author Gregory Morse
 */
public class A293083 extends BinaryBoundary {

  /** Construct the sequence. */
  public A293083() {
    super(4, 2, true, false, false, true);
  }
}
