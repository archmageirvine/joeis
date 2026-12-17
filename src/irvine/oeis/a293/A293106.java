package irvine.oeis.a293;

import irvine.oeis.array.BinaryBoundary;

/**
 * A293106 Number of 7 X n 0..1 arrays with the number of 1's horizontally, diagonally or antidiagonally adjacent to some 0 two less than the number of 0's adjacent to some 1.
 * @author Gregory Morse
 */
public class A293106 extends BinaryBoundary {

  /** Construct the sequence. */
  public A293106() {
    super(7, 2, false, true, true, true);
  }
}
