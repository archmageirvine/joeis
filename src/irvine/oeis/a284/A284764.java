package irvine.oeis.a284;

import irvine.oeis.array.BinaryBoundaryRectangles;

/**
 * A284764 Number of n X n 0..1 arrays with the number of 1's horizontally or vertically adjacent to some 0 one less than the number of 0's adjacent to some 1.
 * @author Gregory Morse
 */
public class A284764 extends BinaryBoundaryRectangles {

  /** Construct the sequence. */
  public A284764() {
    super(true, 1, true, false, false);
  }
}
