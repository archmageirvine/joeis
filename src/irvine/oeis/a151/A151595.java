package irvine.oeis.a151;

import irvine.oeis.CircularMultisetDescents;

/**
 * A151595 Number of permutations of 3 indistinguishable copies of 1..n arranged in a circle with exactly 7 adjacent element pairs in decreasing order.
 * @author Gregory Morse
 */
public class A151595 extends CircularMultisetDescents {

  /** Construct the sequence. */
  public A151595() {
    super(3, 3, 7);
  }
}
