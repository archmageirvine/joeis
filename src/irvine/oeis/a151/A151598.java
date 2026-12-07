package irvine.oeis.a151;

import irvine.oeis.CircularMultisetDescents;

/**
 * A151598 Number of permutations of 4 indistinguishable copies of 1..n arranged in a circle with exactly 3 adjacent element pairs in decreasing order.
 * @author Gregory Morse
 */
public class A151598 extends CircularMultisetDescents {

  /** Construct the sequence. */
  public A151598() {
    super(1, 4, 3);
  }
}
