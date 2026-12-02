package irvine.oeis.a263;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A263888 Number of permutations of [n] containing exactly four occurrences of the consecutive pattern 132.
 * @author Gregory Morse
 */
public class A263888 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A263888() {
    super(9, 4, new int[] {1, 3, 2});
  }
}
