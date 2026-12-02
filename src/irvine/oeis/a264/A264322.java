package irvine.oeis.a264;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A264322 Number of permutations of [n] with exactly three (possibly overlapping) occurrences of the consecutive pattern 3412.
 * @author Gregory Morse
 */
public class A264322 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A264322() {
    super(8, 3, new int[] {3, 4, 1, 2});
  }
}
