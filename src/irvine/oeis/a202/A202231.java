package irvine.oeis.a202;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A202231 Number of permutations avoiding the consecutive pattern 45123.
 * @author Gregory Morse
 */
public class A202231 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A202231() {
    super(1, 0, new int[] {4, 5, 1, 2, 3});
  }
}
