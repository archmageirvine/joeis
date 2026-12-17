package irvine.oeis.a284;

import irvine.oeis.array.BinaryBoundary;

/**
 * A284765 Number of n X 2 0..1 arrays with the number of 1's horizontally or vertically adjacent to some 0 one less than the number of 0's adjacent to some 1.
 * @author Gregory Morse
 */
public class A284765 extends BinaryBoundary {

  /** Construct the sequence. */
  public A284765() {
    super(2, 1, true, true, false, false);
  }
}
