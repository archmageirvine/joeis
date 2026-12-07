package irvine.oeis.a264;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A264896 Number of permutations of [n] with exactly one occurrence of the consecutive pattern 45321.
 * @author Gregory Morse
 */
public class A264896 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A264896() {
    super(5, 1, new int[] {4, 5, 3, 2, 1});
  }
}
