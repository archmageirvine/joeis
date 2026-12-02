package irvine.oeis.a263;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A263894 Number of permutations of [n] containing exactly ten occurrences of the consecutive pattern 132.
 * @author Gregory Morse
 */
public class A263894 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A263894() {
    super(21, 10, new int[] {1, 3, 2});
  }
}
