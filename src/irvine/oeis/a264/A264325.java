package irvine.oeis.a264;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A264325 Number of permutations of [n] with exactly six (possibly overlapping) occurrences of the consecutive pattern 3412.
 * @author Gregory Morse
 */
public class A264325 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A264325() {
    super(14, 6, new int[] {3, 4, 1, 2});
  }
}
