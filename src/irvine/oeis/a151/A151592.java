package irvine.oeis.a151;

import irvine.oeis.CircularMultisetDescents;

/**
 * A151592 Number of permutations of 3 indistinguishable copies of 1..n arranged in a circle with exactly 4 adjacent element pairs in decreasing order.
 * @author Gregory Morse
 */
public class A151592 extends CircularMultisetDescents {

  /** Construct the sequence. */
  public A151592() {
    super(2, 3, 4);
  }
}
