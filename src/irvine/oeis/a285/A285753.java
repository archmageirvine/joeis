package irvine.oeis.a285;

import irvine.oeis.array.BinaryBoundary;

/**
 * A285753 Number of 4 X n 0..1 arrays with the number of 1's horizontally, diagonally or antidiagonally adjacent to some 0 one less than the number of 0's adjacent to some 1.
 * @author Gregory Morse
 */
public class A285753 extends BinaryBoundary {

  /** Construct the sequence. */
  public A285753() {
    super(4, 1, false, true, true, true);
  }
}
