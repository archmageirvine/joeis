package irvine.oeis.a202;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A202226 Number of permutations avoiding the consecutive pattern 34125.
 * @author Gregory Morse
 */
public class A202226 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A202226() {
    super(1, 0, new int[] {3, 4, 1, 2, 5});
  }
}
