package irvine.oeis.a264;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A264329 Number of permutations of [n] with exactly ten (possibly overlapping) occurrences of the consecutive pattern 3412.
 * @author Gregory Morse
 */
public class A264329 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A264329() {
    super(22, 10, new int[] {3, 4, 1, 2});
  }
}
