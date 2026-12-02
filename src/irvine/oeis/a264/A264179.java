package irvine.oeis.a264;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A264179 Number of permutations of [n] with exactly six (possibly overlapping) occurrences of the consecutive pattern 1324.
 * @author Gregory Morse
 */
public class A264179 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A264179() {
    super(14, 6, new int[] {1, 3, 2, 4});
  }
}
