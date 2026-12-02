package irvine.oeis.a264;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A264175 Number of permutations of [n] with exactly two (possibly overlapping) occurrences of the consecutive pattern 1324.
 * @author Gregory Morse
 */
public class A264175 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A264175() {
    super(6, 2, new int[] {1, 3, 2, 4});
  }
}
