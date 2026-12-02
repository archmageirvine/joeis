package irvine.oeis.a151;

import irvine.oeis.CircularMultisetDescents;

/**
 * A151588 Number of permutations of 2 indistinguishable copies of 1..n arranged in a circle with exactly 7 adjacent element pairs in decreasing order.
 * @author Gregory Morse
 */
public class A151588 extends CircularMultisetDescents {

  /** Construct the sequence. */
  public A151588() {
    super(4, 2, 7);
  }
}
