package irvine.oeis.a151;

import irvine.oeis.CircularMultisetDescents;

/**
 * A151593 Number of permutations of 3 indistinguishable copies of 1..n arranged in a circle with exactly 5 adjacent element pairs in decreasing order.
 * @author Gregory Morse
 */
public class A151593 extends CircularMultisetDescents {

  /** Construct the sequence. */
  public A151593() {
    super(2, 3, 5);
  }
}
