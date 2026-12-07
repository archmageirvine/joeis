package irvine.oeis.a151;

import irvine.oeis.CircularMultisetDescents;

/**
 * A151605 Number of permutations of 5 indistinguishable copies of 1..n arranged in a circle with exactly 4 adjacent element pairs in decreasing order.
 * @author Gregory Morse
 */
public class A151605 extends CircularMultisetDescents {

  /** Construct the sequence. */
  public A151605() {
    super(1, 5, 4);
  }
}
