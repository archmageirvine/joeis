package irvine.oeis.a284;

import irvine.oeis.array.BinaryBoundaryRectangles;

/**
 * A284165 T(n,k) = Number of n X k 0..1 arrays with the number of 1's horizontally or vertically adjacent to some 0 equal to the number of 0's adjacent to some 1, with top left element zero.
 * @author Gregory Morse
 */
public class A284165 extends BinaryBoundaryRectangles {

  /** Construct the sequence. */
  public A284165() {
    super(false, 0, true, false, false);
  }
}
