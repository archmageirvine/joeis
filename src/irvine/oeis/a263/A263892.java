package irvine.oeis.a263;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A263892 Number of permutations of [n] containing exactly eight occurrences of the consecutive pattern 132.
 * @author Gregory Morse
 */
public class A263892 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A263892() {
    super(17, 8, new int[] {1, 3, 2});
  }
}
