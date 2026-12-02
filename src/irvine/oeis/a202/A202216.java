package irvine.oeis.a202;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A202216 Number of permutations avoiding the consecutive pattern 34521.
 * @author Gregory Morse
 */
public class A202216 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A202216() {
    super(1, 0, new int[] {3, 4, 5, 2, 1});
  }
}
