package irvine.oeis.a173;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A173938 The number of permutations of [n] avoiding simultaneously consecutive patterns 123 and 231.
 * @author Gregory Morse
 */
public class A173938 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A173938() {
    super(0, 0, new int[] {1, 2, 3}, new int[] {2, 3, 1});
  }
}
