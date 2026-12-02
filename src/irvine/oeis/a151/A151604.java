package irvine.oeis.a151;

import irvine.oeis.CircularMultisetDescents;

/**
 * A151604 Number of permutations of 5 indistinguishable copies of 1..n arranged in a circle with exactly 3 adjacent element pairs in decreasing order.
 * @author Gregory Morse
 */
public class A151604 extends CircularMultisetDescents {

  /** Construct the sequence. */
  public A151604() {
    super(1, 5, 3);
  }
}
