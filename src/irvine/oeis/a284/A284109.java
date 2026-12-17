package irvine.oeis.a284;

import irvine.oeis.array.BinaryBoundary;

/**
 * A284109 Number of n X 4 0..1 arrays with the number of 1's king-move adjacent to some 0 equal to the number of 0's adjacent to some 1, with top left element zero.
 * @author Gregory Morse
 */
public class A284109 extends BinaryBoundary {

  /** Construct the sequence. */
  public A284109() {
    super(4, 0, true, true, true, true);
  }
}
