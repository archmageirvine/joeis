package irvine.oeis.a202;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A202215 Number of permutations avoiding the consecutive pattern 43251.
 * @author Gregory Morse
 */
public class A202215 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A202215() {
    super(1, 0, new int[] {4, 3, 2, 5, 1});
  }
}
