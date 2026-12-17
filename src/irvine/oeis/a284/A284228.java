package irvine.oeis.a284;

import irvine.oeis.array.BinaryBoundary;

/**
 * A284228 Number of 7 X n 0..1 arrays with the number of 1's horizontally or antidiagonally adjacent to some 0 equal to the number of 0's adjacent to some 1, with top left element zero.
 * @author Gregory Morse
 */
public class A284228 extends BinaryBoundary {

  /** Construct the sequence. */
  public A284228() {
    super(7, 0, false, true, false, true);
  }
}
