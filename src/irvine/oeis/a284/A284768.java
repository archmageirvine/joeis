package irvine.oeis.a284;

import irvine.oeis.array.BinaryBoundary;

/**
 * A284768 Number of n X 5 0..1 arrays with the number of 1's horizontally or vertically adjacent to some 0 one less than the number of 0's adjacent to some 1.
 * @author Gregory Morse
 */
public class A284768 extends BinaryBoundary {

  /** Construct the sequence. */
  public A284768() {
    super(5, 1, true, true, false, false);
  }
}
