package irvine.oeis.a151;

import irvine.oeis.CircularMultisetDescents;

/**
 * A151599 Number of permutations of 4 indistinguishable copies of 1..n arranged in a circle with exactly 4 adjacent element pairs in decreasing order.
 * @author Gregory Morse
 */
public class A151599 extends CircularMultisetDescents {

  /** Construct the sequence. */
  public A151599() {
    super(1, 4, 4);
  }
}
