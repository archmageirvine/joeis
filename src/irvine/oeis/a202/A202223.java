package irvine.oeis.a202;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A202223 Number of permutations avoiding the consecutive pattern 45213.
 * @author Gregory Morse
 */
public class A202223 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A202223() {
    super(1, 0, new int[] {4, 5, 2, 1, 3});
  }
}
