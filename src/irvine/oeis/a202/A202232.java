package irvine.oeis.a202;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A202232 Number of permutations avoiding the consecutive pattern 41352.
 * @author Gregory Morse
 */
public class A202232 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A202232() {
    super(1, 0, new int[] {4, 1, 3, 5, 2});
  }
}
