package irvine.oeis.a151;

import irvine.oeis.CircularMultisetDescents;

/**
 * A151586 Number of permutations of 2 indistinguishable copies of 1..n arranged in a circle with exactly 5 adjacent element pairs in decreasing order.
 * @author Gregory Morse
 */
public class A151586 extends CircularMultisetDescents {

  /** Construct the sequence. */
  public A151586() {
    super(3, 2, 5);
  }
}
