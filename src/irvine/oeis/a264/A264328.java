package irvine.oeis.a264;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A264328 Number of permutations of [n] with exactly nine (possibly overlapping) occurrences of the consecutive pattern 3412.
 * @author Gregory Morse
 */
public class A264328 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A264328() {
    super(20, 9, new int[] {3, 4, 1, 2});
  }
}
