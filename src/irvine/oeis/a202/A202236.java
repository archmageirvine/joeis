package irvine.oeis.a202;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A202236 Number of permutations avoiding the consecutive pattern 35241.
 * @author Gregory Morse
 */
public class A202236 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A202236() {
    super(1, 0, new int[] {3, 5, 2, 4, 1});
  }
}
