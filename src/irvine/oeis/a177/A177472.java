package irvine.oeis.a177;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A177472 Number of permutations of order n avoiding the consecutive pattern 11'2'2.
 * @author Gregory Morse
 */
public class A177472 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A177472() {
    super(0, 0, new int[] {1, 2, 3, 4}, new int[] {1, 2, 4, 3}, new int[] {1, 3, 4, 2}, new int[] {2, 1, 3, 4}, new int[] {2, 1, 4, 3}, new int[] {3, 1, 2, 4});
  }
}
