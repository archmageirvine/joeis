package irvine.oeis.a285;

import irvine.oeis.array.BinaryBoundary;

/**
 * A285029 Number of n X 7 0..1 arrays with the number of 1's horizontally, antidiagonally or vertically adjacent to some 0 one less than the number of 0's adjacent to some 1.
 * @author Gregory Morse
 */
public class A285029 extends BinaryBoundary {

  /** Construct the sequence. */
  public A285029() {
    super(7, 1, true, true, false, true);
  }
}
