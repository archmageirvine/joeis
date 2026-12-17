package irvine.oeis.a285;

import irvine.oeis.array.BinaryBoundary;

/**
 * A285024 Number of n X 2 0..1 arrays with the number of 1's horizontally, antidiagonally or vertically adjacent to some 0 one less than the number of 0's adjacent to some 1.
 * @author Gregory Morse
 */
public class A285024 extends BinaryBoundary {

  /** Construct the sequence. */
  public A285024() {
    super(2, 1, true, true, false, true);
  }
}
