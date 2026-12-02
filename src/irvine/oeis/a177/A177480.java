package irvine.oeis.a177;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A177480 Number of permutations of order n avoiding the consecutive pattern egfh with e&lt;f, e&lt;h, g&lt;f and g&lt;h.
 * @author Gregory Morse
 */
public class A177480 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A177480() {
    super(0, 0, new int[] {1, 2, 3, 4}, new int[] {1, 2, 4, 3}, new int[] {2, 1, 3, 4}, new int[] {2, 1, 4, 3});
  }
}
