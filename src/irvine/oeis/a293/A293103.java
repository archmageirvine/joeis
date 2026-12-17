package irvine.oeis.a293;

import irvine.oeis.array.BinaryBoundary;

/**
 * A293103 Number of 4 X n 0..1 arrays with the number of 1's horizontally, diagonally or antidiagonally adjacent to some 0 two less than the number of 0's adjacent to some 1.
 * @author Gregory Morse
 */
public class A293103 extends BinaryBoundary {

  /** Construct the sequence. */
  public A293103() {
    super(4, 2, false, true, true, true);
  }
}
