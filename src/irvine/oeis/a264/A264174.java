package irvine.oeis.a264;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A264174 Number of permutations of [n] with exactly one occurrence of the consecutive pattern 1324.
 * @author Gregory Morse
 */
public class A264174 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A264174() {
    super(4, 1, new int[] {1, 3, 2, 4});
  }
}
