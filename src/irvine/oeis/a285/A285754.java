package irvine.oeis.a285;

import irvine.oeis.array.BinaryBoundary;

/**
 * A285754 Number of 5 X n 0..1 arrays with the number of 1's horizontally, diagonally or antidiagonally adjacent to some 0 one less than the number of 0's adjacent to some 1.
 * @author Gregory Morse
 */
public class A285754 extends BinaryBoundary {

  /** Construct the sequence. */
  public A285754() {
    super(5, 1, false, true, true, true);
  }
}
