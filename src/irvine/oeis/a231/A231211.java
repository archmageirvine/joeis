package irvine.oeis.a231;

import irvine.oeis.ConsecutiveStepPatternSequence;

/**
 * A231211 Number of permutations of [n] avoiding simultaneously consecutive patterns 123, 1432, 2431, and 3421.
 * @author Gregory Morse
 */
public class A231211 extends ConsecutiveStepPatternSequence {

  /** Construct the sequence. */
  public A231211() {
    super(0, 0, "UU", "UDD");
  }
}
