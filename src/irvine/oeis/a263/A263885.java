package irvine.oeis.a263;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A263885 Number of permutations of [n] containing exactly one occurrence of the consecutive pattern 132.
 * @author Gregory Morse
 */
public class A263885 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A263885() {
    super(3, 1, new int[] {1, 3, 2});
  }
}
