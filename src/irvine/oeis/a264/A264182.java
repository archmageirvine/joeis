package irvine.oeis.a264;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A264182 Number of permutations of [n] with exactly nine (possibly overlapping) occurrences of the consecutive pattern 1324.
 * @author Gregory Morse
 */
public class A264182 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A264182() {
    super(20, 9, new int[] {1, 3, 2, 4});
  }
}
