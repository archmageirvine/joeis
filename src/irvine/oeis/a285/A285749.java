package irvine.oeis.a285;

import irvine.oeis.array.BinaryBoundary;

/**
 * A285749 Number of n X 7 0..1 arrays with the number of 1's horizontally, diagonally or antidiagonally adjacent to some 0 one less than the number of 0's adjacent to some 1.
 * @author Gregory Morse
 */
public class A285749 extends BinaryBoundary {

  /** Construct the sequence. */
  public A285749() {
    super(7, 1, true, false, true, true);
  }
}
