package irvine.oeis.a285;

import irvine.oeis.array.BinaryBoundary;

/**
 * A285755 Number of 6 X n 0..1 arrays with the number of 1's horizontally, diagonally or antidiagonally adjacent to some 0 one less than the number of 0's adjacent to some 1.
 * @author Gregory Morse
 */
public class A285755 extends BinaryBoundary {

  /** Construct the sequence. */
  public A285755() {
    super(6, 1, false, true, true, true);
  }
}
