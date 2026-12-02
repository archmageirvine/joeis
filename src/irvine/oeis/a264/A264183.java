package irvine.oeis.a264;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A264183 Number of permutations of [n] with exactly ten (possibly overlapping) occurrences of the consecutive pattern 1324.
 * @author Gregory Morse
 */
public class A264183 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A264183() {
    super(22, 10, new int[] {1, 3, 2, 4});
  }
}
