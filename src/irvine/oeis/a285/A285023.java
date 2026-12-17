package irvine.oeis.a285;

import irvine.oeis.array.BinaryBoundaryRectangles;

/**
 * A285023 Number of n X n 0..1 arrays with the number of 1's horizontally, antidiagonally or vertically adjacent to some 0 one less than the number of 0's adjacent to some 1.
 * @author Gregory Morse
 */
public class A285023 extends BinaryBoundaryRectangles {

  /** Construct the sequence. */
  public A285023() {
    super(true, 1, true, false, true);
  }
}
