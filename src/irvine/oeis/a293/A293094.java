package irvine.oeis.a293;

import irvine.oeis.array.BinaryBoundaryRectangles;

/**
 * A293094 Number of n X n 0..1 arrays with the number of 1's horizontally, diagonally or antidiagonally adjacent to some 0 two less than the number of 0's adjacent to some 1.
 * @author Gregory Morse
 */
public class A293094 extends BinaryBoundaryRectangles {

  /** Construct the sequence. */
  public A293094() {
    super(true, 2, false, true, true);
  }
}
