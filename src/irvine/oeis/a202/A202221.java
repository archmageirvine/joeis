package irvine.oeis.a202;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A202221 Number of permutations avoiding the consecutive pattern 41523.
 * @author Gregory Morse
 */
public class A202221 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A202221() {
    super(1, 0, new int[] {4, 1, 5, 2, 3});
  }
}
