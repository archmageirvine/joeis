package irvine.oeis.a177;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A177473 Number of permutations of order n avoiding the consecutive pattern 12'1'2.
 * @author Gregory Morse
 */
public class A177473 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A177473() {
    super(0, 0, new int[] {1, 3, 2, 4}, new int[] {1, 4, 2, 3}, new int[] {1, 4, 3, 2}, new int[] {2, 3, 1, 4}, new int[] {2, 4, 1, 3}, new int[] {3, 2, 1, 4});
  }
}
