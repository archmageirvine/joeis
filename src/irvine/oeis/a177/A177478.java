package irvine.oeis.a177;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A177478 Permutations avoiding the consecutive patterns 4312 and 4213.
 * @author Gregory Morse
 */
public class A177478 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A177478() {
    super(0, 0, new int[] {4, 3, 1, 2}, new int[] {4, 2, 1, 3});
  }
}
