package irvine.oeis.a264;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A264327 Number of permutations of [n] with exactly eight (possibly overlapping) occurrences of the consecutive pattern 3412.
 * @author Gregory Morse
 */
public class A264327 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A264327() {
    super(18, 8, new int[] {3, 4, 1, 2});
  }
}
