package irvine.oeis.a202;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A202217 Number of permutations avoiding the consecutive pattern 45132.
 * @author Gregory Morse
 */
public class A202217 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A202217() {
    super(1, 0, new int[] {4, 5, 1, 3, 2});
  }
}
