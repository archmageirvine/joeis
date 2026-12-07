package irvine.oeis.a117;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A117156 Number of permutations avoiding the consecutive pattern 1342.
 * @author Gregory Morse
 */
public class A117156 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A117156() {
    super(0, 0, new int[] {1, 3, 4, 2});
  }
}
