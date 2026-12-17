package irvine.oeis.a284;

import irvine.oeis.array.BinaryBoundary;

/**
 * A284452 Number of n X 5 0..1 arrays with the number of 1's king-move adjacent to some 0 one less than the number of 0's adjacent to some 1.
 * @author Gregory Morse
 */
public class A284452 extends BinaryBoundary {

  /** Construct the sequence. */
  public A284452() {
    super(5, 1, true, true, true, true);
  }
}
