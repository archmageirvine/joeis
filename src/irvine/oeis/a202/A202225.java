package irvine.oeis.a202;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A202225 Number of permutations avoiding the consecutive pattern 43521.
 * @author Gregory Morse
 */
public class A202225 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A202225() {
    super(1, 0, new int[] {4, 3, 5, 2, 1});
  }
}
