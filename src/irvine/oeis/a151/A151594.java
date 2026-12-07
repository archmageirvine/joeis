package irvine.oeis.a151;

import irvine.oeis.CircularMultisetDescents;

/**
 * A151594 Number of permutations of 3 indistinguishable copies of 1..n arranged in a circle with exactly 6 adjacent element pairs in decreasing order.
 * @author Gregory Morse
 */
public class A151594 extends CircularMultisetDescents {

  /** Construct the sequence. */
  public A151594() {
    super(2, 3, 6);
  }
}
