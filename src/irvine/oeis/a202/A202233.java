package irvine.oeis.a202;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A202233 Number of permutations avoiding the consecutive pattern 45231.
 * @author Gregory Morse
 */
public class A202233 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A202233() {
    super(1, 0, new int[] {4, 5, 2, 3, 1});
  }
}
