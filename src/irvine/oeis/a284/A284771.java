package irvine.oeis.a284;

import irvine.oeis.array.BinaryBoundaryRectangles;

/**
 * A284771 T(n,k) = Number of n X k 0..1 arrays with the number of 1's horizontally or vertically adjacent to some 0 one less than the number of 0's adjacent to some 1.
 * @author Gregory Morse
 */
public class A284771 extends BinaryBoundaryRectangles {

  /** Construct the sequence. */
  public A284771() {
    super(false, 1, true, false, false);
  }
}
