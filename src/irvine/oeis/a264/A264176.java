package irvine.oeis.a264;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A264176 Number of permutations of [n] with exactly three (possibly overlapping) occurrences of the consecutive pattern 1324.
 * @author Gregory Morse
 */
public class A264176 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A264176() {
    super(8, 3, new int[] {1, 3, 2, 4});
  }
}
