package irvine.oeis.a285;

import irvine.oeis.array.BinaryBoundary;

/**
 * A285150 Number of n X 6 0..1 arrays with the number of 1's horizontally or antidiagonally adjacent to some 0 one less than the number of 0's adjacent to some 1.
 * @author Gregory Morse
 */
public class A285150 extends BinaryBoundary {

  /** Construct the sequence. */
  public A285150() {
    super(6, 1, true, false, false, true);
  }
}
