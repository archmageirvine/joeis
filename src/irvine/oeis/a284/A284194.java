package irvine.oeis.a284;

import irvine.oeis.array.BinaryBoundary;

/**
 * A284194 Number of n X 3 0..1 arrays with the number of 1's horizontally, antidiagonally or vertically adjacent to some 0 equal to the number of 0's adjacent to some 1, with top left element zero.
 * @author Gregory Morse
 */
public class A284194 extends BinaryBoundary {

  /** Construct the sequence. */
  public A284194() {
    super(3, 0, true, true, false, true);
  }
}
