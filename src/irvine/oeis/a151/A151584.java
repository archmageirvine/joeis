package irvine.oeis.a151;

import irvine.oeis.CircularMultisetDescents;

/**
 * A151584 Number of permutations of 2 indistinguishable copies of 1..n arranged in a circle with exactly 3 adjacent element pairs in decreasing order.
 * @author Gregory Morse
 */
public class A151584 extends CircularMultisetDescents {

  /** Construct the sequence. */
  public A151584() {
    super(2, 2, 3);
  }
}
