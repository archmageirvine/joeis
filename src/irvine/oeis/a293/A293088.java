package irvine.oeis.a293;

import irvine.oeis.array.BinaryBoundary;

/**
 * A293088 Number of 2 X n 0..1 arrays with the number of 1's horizontally or antidiagonally adjacent to some 0 two less than the number of 0's adjacent to some 1.
 * @author Gregory Morse
 */
public class A293088 extends BinaryBoundary {

  /** Construct the sequence. */
  public A293088() {
    super(2, 2, false, true, false, true);
  }
}
