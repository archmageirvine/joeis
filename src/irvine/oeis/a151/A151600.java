package irvine.oeis.a151;

import irvine.oeis.CircularMultisetDescents;

/**
 * A151600 Number of permutations of 4 indistinguishable copies of 1..n arranged in a circle with exactly 5 adjacent element pairs in decreasing order.
 * @author Gregory Morse
 */
public class A151600 extends CircularMultisetDescents {

  /** Construct the sequence. */
  public A151600() {
    super(2, 4, 5);
  }
}
