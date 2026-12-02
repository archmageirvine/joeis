package irvine.oeis.a202;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A202230 Number of permutations avoiding the consecutive pattern 42531.
 * @author Gregory Morse
 */
public class A202230 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A202230() {
    super(1, 0, new int[] {4, 2, 5, 3, 1});
  }
}
