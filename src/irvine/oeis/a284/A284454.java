package irvine.oeis.a284;

import irvine.oeis.array.BinaryBoundary;

/**
 * A284454 Number of n X 7 0..1 arrays with the number of 1's king-move adjacent to some 0 one less than the number of 0's adjacent to some 1.
 * @author Gregory Morse
 */
public class A284454 extends BinaryBoundary {

  /** Construct the sequence. */
  public A284454() {
    super(7, 1, true, true, true, true);
  }
}
