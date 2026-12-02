package irvine.oeis.a202;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A202213 Number of permutations of [n] avoiding the consecutive pattern 45321.
 * @author Gregory Morse
 */
public class A202213 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A202213() {
    super(0, 0, new int[] {4, 5, 3, 2, 1});
  }
}
