package irvine.oeis.a202;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A202234 Number of permutations avoiding the consecutive pattern 35124.
 * @author Gregory Morse
 */
public class A202234 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A202234() {
    super(1, 0, new int[] {3, 5, 1, 2, 4});
  }
}
