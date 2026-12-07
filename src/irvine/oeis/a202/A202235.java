package irvine.oeis.a202;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A202235 Number of permutations avoiding the consecutive pattern 32415.
 * @author Gregory Morse
 */
public class A202235 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A202235() {
    super(1, 0, new int[] {3, 2, 4, 1, 5});
  }
}
