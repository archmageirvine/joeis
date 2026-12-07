package irvine.oeis.a202;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A202222 Number of permutations avoiding the consecutive pattern 23451.
 * @author Gregory Morse
 */
public class A202222 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A202222() {
    super(1, 0, new int[] {2, 3, 4, 5, 1});
  }
}
