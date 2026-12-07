package irvine.oeis.a202;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A202224 Number of permutations avoiding the consecutive pattern 42351.
 * @author Gregory Morse
 */
public class A202224 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A202224() {
    super(1, 0, new int[] {4, 2, 3, 5, 1});
  }
}
