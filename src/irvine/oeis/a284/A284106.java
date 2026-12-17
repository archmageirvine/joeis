package irvine.oeis.a284;

import irvine.oeis.array.BinaryBoundaryRectangles;

/**
 * A284106 Number of n X n 0..1 arrays with the number of 1's king-move adjacent to some 0 equal to the number of 0's adjacent to some 1, with top left element zero.
 * @author Gregory Morse
 */
public class A284106 extends BinaryBoundaryRectangles {

  /** Construct the sequence. */
  public A284106() {
    super(true, 0, true, true, true);
  }
}
