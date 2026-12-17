package irvine.oeis.a284;

import irvine.oeis.array.BinaryBoundary;

/**
 * A284107 Number of n X 2 0..1 arrays with the number of 1's king-move adjacent to some 0 equal to the number of 0's adjacent to some 1, with top left element zero.
 * @author Gregory Morse
 */
public class A284107 extends BinaryBoundary {

  /** Construct the sequence. */
  public A284107() {
    super(2, 0, true, true, true, true);
  }
}
