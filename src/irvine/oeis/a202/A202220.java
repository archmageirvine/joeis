package irvine.oeis.a202;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A202220 Number of permutations avoiding the consecutive pattern 53241.
 * @author Gregory Morse
 */
public class A202220 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A202220() {
    super(1, 0, new int[] {5, 3, 2, 4, 1});
  }
}
