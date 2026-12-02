package irvine.oeis.a264;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A264326 Number of permutations of [n] with exactly seven (possibly overlapping) occurrences of the consecutive pattern 3412.
 * @author Gregory Morse
 */
public class A264326 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A264326() {
    super(16, 7, new int[] {3, 4, 1, 2});
  }
}
