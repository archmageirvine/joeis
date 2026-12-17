package irvine.oeis.a284;

import irvine.oeis.array.BinaryBoundary;

/**
 * A284223 Number of 2 X n 0..1 arrays with the number of 1's horizontally or antidiagonally adjacent to some 0 equal to the number of 0's adjacent to some 1, with top left element zero.
 * @author Gregory Morse
 */
public class A284223 extends BinaryBoundary {

  /** Construct the sequence. */
  public A284223() {
    super(2, 0, false, true, false, true);
  }
}
