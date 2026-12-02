package irvine.oeis.a263;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A263887 Number of permutations of [n] containing exactly three occurrences of the consecutive pattern 132.
 * @author Gregory Morse
 */
public class A263887 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A263887() {
    super(7, 3, new int[] {1, 3, 2});
  }
}
