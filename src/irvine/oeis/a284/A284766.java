package irvine.oeis.a284;

import irvine.oeis.array.BinaryBoundary;

/**
 * A284766 Number of n X 3 0..1 arrays with the number of 1's horizontally or vertically adjacent to some 0 one less than the number of 0's adjacent to some 1.
 * @author Gregory Morse
 */
public class A284766 extends BinaryBoundary {

  /** Construct the sequence. */
  public A284766() {
    super(3, 1, true, true, false, false);
  }
}
