package irvine.oeis.a151;

import irvine.oeis.CircularMultisetDescents;

/**
 * A151585 Number of permutations of 2 indistinguishable copies of 1..n arranged in a circle with exactly 4 adjacent element pairs in decreasing order.
 * @author Gregory Morse
 */
public class A151585 extends CircularMultisetDescents {

  /** Construct the sequence. */
  public A151585() {
    super(2, 2, 4);
  }
}
