package irvine.oeis.a264;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A264180 Number of permutations of [n] with exactly seven (possibly overlapping) occurrences of the consecutive pattern 1324.
 * @author Gregory Morse
 */
public class A264180 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A264180() {
    super(16, 7, new int[] {1, 3, 2, 4});
  }
}
