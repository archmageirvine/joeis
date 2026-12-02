package irvine.oeis.a263;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A263889 Number of permutations of [n] containing exactly five occurrences of the consecutive pattern 132.
 * @author Gregory Morse
 */
public class A263889 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A263889() {
    super(11, 5, new int[] {1, 3, 2});
  }
}
