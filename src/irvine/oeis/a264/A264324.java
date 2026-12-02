package irvine.oeis.a264;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A264324 Number of permutations of [n] with exactly five (possibly overlapping) occurrences of the consecutive pattern 3412.
 * @author Gregory Morse
 */
public class A264324 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A264324() {
    super(12, 5, new int[] {3, 4, 1, 2});
  }
}
