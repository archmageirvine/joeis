package irvine.oeis.a293;

import irvine.oeis.array.BinaryBoundary;

/**
 * A293086 Number of n X 7 0..1 arrays with the number of 1's horizontally or antidiagonally adjacent to some 0 two less than the number of 0's adjacent to some 1.
 * @author Gregory Morse
 */
public class A293086 extends BinaryBoundary {

  /** Construct the sequence. */
  public A293086() {
    super(7, 2, true, false, false, true);
  }
}
