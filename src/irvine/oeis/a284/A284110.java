package irvine.oeis.a284;

import irvine.oeis.array.BinaryBoundary;

/**
 * A284110 Number of n X 5 0..1 arrays with the number of 1's king-move adjacent to some 0 equal to the number of 0's adjacent to some 1, with top left element zero.
 * @author Gregory Morse
 */
public class A284110 extends BinaryBoundary {

  /** Construct the sequence. */
  public A284110() {
    super(5, 0, true, true, true, true);
  }
}
