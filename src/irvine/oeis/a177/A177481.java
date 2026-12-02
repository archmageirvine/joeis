package irvine.oeis.a177;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A177481 Number of permutations of order n avoiding the consecutive pattern efgh with e&lt;f, e&lt;h, g&lt;f and g&lt;h.
 * @author Gregory Morse
 */
public class A177481 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A177481() {
    super(0, 0, new int[] {1, 3, 2, 4}, new int[] {1, 4, 2, 3}, new int[] {2, 3, 1, 4}, new int[] {2, 4, 1, 3});
  }
}
