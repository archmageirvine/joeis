package irvine.oeis.a376;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A376694 Number of permutations of order n avoiding consecutive pattern 121'3.
 * @author Gregory Morse
 */
public class A376694 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A376694() {
    super(0, 0, new int[] {1, 3, 2, 4}, new int[] {2, 3, 1, 4});
  }
}
