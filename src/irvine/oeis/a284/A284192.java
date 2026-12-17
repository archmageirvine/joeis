package irvine.oeis.a284;

import irvine.oeis.array.BinaryBoundaryRectangles;

/**
 * A284192 Number of n X n 0..1 arrays with the number of 1's horizontally, antidiagonally or vertically adjacent to some 0 equal to the number of 0's adjacent to some 1, with top left element zero.
 * @author Gregory Morse
 */
public class A284192 extends BinaryBoundaryRectangles {

  /** Construct the sequence. */
  public A284192() {
    super(true, 0, true, false, true);
  }
}
