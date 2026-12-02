package irvine.oeis.a177;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A177470 Number of permutations of order n avoiding the consecutive pattern 11'22'.
 * @author Gregory Morse
 */
public class A177470 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A177470() {
    super(0, 0, new int[] {1, 2, 3, 4}, new int[] {1, 2, 4, 3}, new int[] {1, 3, 2, 4}, new int[] {2, 1, 3, 4}, new int[] {2, 1, 4, 3}, new int[] {3, 1, 4, 2});
  }
}
