package irvine.oeis.a263;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A263886 Number of permutations of [n] containing exactly two occurrences of the consecutive pattern 132.
 * @author Gregory Morse
 */
public class A263886 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A263886() {
    super(5, 2, new int[] {1, 3, 2});
  }
}
