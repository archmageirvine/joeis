package irvine.oeis.a202;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A202214 Number of permutations avoiding the consecutive pattern 53421.
 * @author Gregory Morse
 */
public class A202214 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A202214() {
    super(1, 0, new int[] {5, 3, 4, 2, 1});
  }
}
