package irvine.oeis.a293;

import irvine.oeis.array.BinaryBoundary;

/**
 * A293084 Number of n X 5 0..1 arrays with the number of 1's horizontally or antidiagonally adjacent to some 0 two less than the number of 0's adjacent to some 1.
 * @author Gregory Morse
 */
public class A293084 extends BinaryBoundary {

  /** Construct the sequence. */
  public A293084() {
    super(5, 2, true, false, false, true);
  }
}
