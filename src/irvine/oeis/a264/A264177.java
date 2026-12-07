package irvine.oeis.a264;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A264177 Number of permutations of [n] with exactly four (possibly overlapping) occurrences of the consecutive pattern 1324.
 * @author Gregory Morse
 */
public class A264177 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A264177() {
    super(10, 4, new int[] {1, 3, 2, 4});
  }
}
