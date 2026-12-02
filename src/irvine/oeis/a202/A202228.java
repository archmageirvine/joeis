package irvine.oeis.a202;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A202228 Number of permutations avoiding the consecutive pattern 52341.
 * @author Gregory Morse
 */
public class A202228 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A202228() {
    super(1, 0, new int[] {5, 2, 3, 4, 1});
  }
}
