package irvine.oeis.a285;

import irvine.oeis.array.BinaryBoundary;

/**
 * A285752 Number of 3 X n 0..1 arrays with the number of 1's horizontally, diagonally or antidiagonally adjacent to some 0 one less than the number of 0's adjacent to some 1.
 * @author Gregory Morse
 */
public class A285752 extends BinaryBoundary {

  /** Construct the sequence. */
  public A285752() {
    super(3, 1, false, true, true, true);
  }
}
