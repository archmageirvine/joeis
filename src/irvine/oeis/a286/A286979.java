package irvine.oeis.a286;

import irvine.oeis.array.BinaryBoundaryRectangles;

/**
 * A286979 T(n,k) = Number of n X k 0..1 arrays with the number of 1's horizontally or vertically adjacent to some 0 two less than the number of 0's adjacent to some 1.
 * @author Gregory Morse
 */
public class A286979 extends BinaryBoundaryRectangles {

  /** Construct the sequence. */
  public A286979() {
    super(false, 2, true, false, false);
  }
}
