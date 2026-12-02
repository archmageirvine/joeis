package irvine.oeis.a177;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A177475 Number of permutations of order n avoiding the consecutive pattern 131'2.
 * @author Gregory Morse
 */
public class A177475 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A177475() {
    super(0, 0, new int[] {1, 3, 4, 2}, new int[] {1, 4, 2, 3}, new int[] {1, 4, 3, 2}, new int[] {2, 4, 1, 3});
  }
}
