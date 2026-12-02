package irvine.oeis.a117;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A117226 Number of permutations of [n] avoiding the consecutive pattern 1243.
 * @author Gregory Morse
 */
public class A117226 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A117226() {
    super(0, 0, new int[] {1, 2, 4, 3});
  }
}
