package irvine.oeis.a289;

import irvine.oeis.array.BinaryBoundaryRectangles;

/**
 * A289644 Number of n X n 0..1 arrays with the number of 1's horizontally, antidiagonally or vertically adjacent to some 0 two less than the number of 0's adjacent to some 1.
 * @author Gregory Morse
 */
public class A289644 extends BinaryBoundaryRectangles {

  /** Construct the sequence. */
  public A289644() {
    super(true, 2, true, false, true);
  }
}
