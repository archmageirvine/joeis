package irvine.oeis.a151;

import irvine.oeis.CircularMultisetDescents;

/**
 * A151596 Number of permutations of 3 indistinguishable copies of 1..n arranged in a circle with exactly 8 adjacent element pairs in decreasing order.
 * @author Gregory Morse
 */
public class A151596 extends CircularMultisetDescents {

  /** Construct the sequence. */
  public A151596() {
    super(3, 3, 8);
  }
}
