package irvine.oeis.a111;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A111004 Number of permutations avoiding a consecutive 132 pattern.
 * @author Gregory Morse
 */
public class A111004 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A111004() {
    super(0, 0, new int[] {1, 3, 2});
  }
}
