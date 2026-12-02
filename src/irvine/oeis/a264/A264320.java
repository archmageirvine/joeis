package irvine.oeis.a264;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A264320 Number of permutations of [n] with exactly one occurrence of the consecutive pattern 3412.
 * @author Gregory Morse
 */
public class A264320 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A264320() {
    super(4, 1, new int[] {3, 4, 1, 2});
  }
}
