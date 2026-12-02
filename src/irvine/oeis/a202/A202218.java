package irvine.oeis.a202;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A202218 Number of permutations avoiding the consecutive pattern 32451.
 * @author Gregory Morse
 */
public class A202218 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A202218() {
    super(1, 0, new int[] {3, 2, 4, 5, 1});
  }
}
