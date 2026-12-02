package irvine.oeis.a202;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A202227 Number of permutations avoiding the consecutive pattern 41532.
 * @author Gregory Morse
 */
public class A202227 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A202227() {
    super(1, 0, new int[] {4, 1, 5, 3, 2});
  }
}
