package irvine.oeis.a151;

import irvine.oeis.CircularMultisetDescents;

/**
 * A151608 Number of permutations of 6 indistinguishable copies of 1..n arranged in a circle with exactly 3 adjacent element pairs in decreasing order.
 * @author Gregory Morse
 */
public class A151608 extends CircularMultisetDescents {

  /** Construct the sequence. */
  public A151608() {
    super(1, 6, 3);
  }
}
