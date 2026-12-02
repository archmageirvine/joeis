package irvine.oeis.a151;

import irvine.oeis.CircularMultisetDescents;

/**
 * A151591 Number of permutations of 3 indistinguishable copies of 1..n arranged in a circle with exactly 3 adjacent element pairs in decreasing order.
 * @author Gregory Morse
 */
public class A151591 extends CircularMultisetDescents {

  /** Construct the sequence. */
  public A151591() {
    super(1, 3, 3);
  }
}
