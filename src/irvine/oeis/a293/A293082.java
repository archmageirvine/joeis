package irvine.oeis.a293;

import irvine.oeis.array.BinaryBoundary;

/**
 * A293082 Number of n X 3 0..1 arrays with the number of 1's horizontally or antidiagonally adjacent to some 0 two less than the number of 0's adjacent to some 1.
 * @author Gregory Morse
 */
public class A293082 extends BinaryBoundary {

  /** Construct the sequence. */
  public A293082() {
    super(3, 2, true, false, false, true);
  }
}
