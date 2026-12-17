package irvine.oeis.a293;

import irvine.oeis.array.BinaryBoundary;

/**
 * A293092 Number of 6 X n 0..1 arrays with the number of 1's horizontally or antidiagonally adjacent to some 0 two less than the number of 0's adjacent to some 1.
 * @author Gregory Morse
 */
public class A293092 extends BinaryBoundary {

  /** Construct the sequence. */
  public A293092() {
    super(6, 2, false, true, false, true);
  }
}
