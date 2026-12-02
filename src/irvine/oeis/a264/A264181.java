package irvine.oeis.a264;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A264181 Number of permutations of [n] with exactly eight (possibly overlapping) occurrences of the consecutive pattern 1324.
 * @author Gregory Morse
 */
public class A264181 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A264181() {
    super(18, 8, new int[] {1, 3, 2, 4});
  }
}
