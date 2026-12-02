package irvine.oeis.a202;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A202229 Number of permutations avoiding the consecutive pattern 41253.
 * @author Gregory Morse
 */
public class A202229 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A202229() {
    super(1, 0, new int[] {4, 1, 2, 5, 3});
  }
}
