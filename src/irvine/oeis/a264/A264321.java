package irvine.oeis.a264;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A264321 Number of permutations of [n] with exactly two (possibly overlapping) occurrences of the consecutive pattern 3412.
 * @author Gregory Morse
 */
public class A264321 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A264321() {
    super(6, 2, new int[] {3, 4, 1, 2});
  }
}
