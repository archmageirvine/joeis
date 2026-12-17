package irvine.oeis.a285;

import irvine.oeis.array.BinaryBoundary;

/**
 * A285153 Number of 2 X n 0..1 arrays with the number of 1's horizontally or antidiagonally adjacent to some 0 one less than the number of 0's adjacent to some 1.
 * @author Gregory Morse
 */
public class A285153 extends BinaryBoundary {

  /** Construct the sequence. */
  public A285153() {
    super(2, 1, false, true, false, true);
  }
}
