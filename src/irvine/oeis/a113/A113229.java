package irvine.oeis.a113;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A113229 Number of permutations avoiding the consecutive pattern 3412.
 * @author Gregory Morse
 */
public class A113229 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A113229() {
    super(0, 0, new int[] {3, 4, 1, 2});
  }
}
