package irvine.oeis.a263;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A263893 Number of permutations of [n] containing exactly nine occurrences of the consecutive pattern 132.
 * @author Gregory Morse
 */
public class A263893 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A263893() {
    super(19, 9, new int[] {1, 3, 2});
  }
}
