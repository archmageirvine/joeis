package irvine.oeis.a284;

import irvine.oeis.array.BinaryBoundary;

/**
 * A284769 Number of n X 6 0..1 arrays with the number of 1's horizontally or vertically adjacent to some 0 one less than the number of 0's adjacent to some 1.
 * @author Gregory Morse
 */
public class A284769 extends BinaryBoundary {

  /** Construct the sequence. */
  public A284769() {
    super(6, 1, true, true, false, false);
  }
}
