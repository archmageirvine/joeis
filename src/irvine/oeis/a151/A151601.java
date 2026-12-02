package irvine.oeis.a151;

import irvine.oeis.CircularMultisetDescents;

/**
 * A151601 Number of permutations of 4 indistinguishable copies of 1..n arranged in a circle with exactly 6 adjacent element pairs in decreasing order.
 * @author Gregory Morse
 */
public class A151601 extends CircularMultisetDescents {

  /** Construct the sequence. */
  public A151601() {
    super(2, 4, 6);
  }
}
