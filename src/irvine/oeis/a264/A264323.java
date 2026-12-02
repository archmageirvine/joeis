package irvine.oeis.a264;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A264323 Number of permutations of [n] with exactly four (possibly overlapping) occurrences of the consecutive pattern 3412.
 * @author Gregory Morse
 */
public class A264323 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A264323() {
    super(10, 4, new int[] {3, 4, 1, 2});
  }
}
