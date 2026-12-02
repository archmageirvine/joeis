package irvine.oeis.a231;

import irvine.oeis.ConsecutiveStepPatternSequence;

/**
 * A231228 Number of permutations of [n] with exactly one occurrence of one of the consecutive patterns 123, 1432, 2431, 3421.
 * @author Gregory Morse
 */
public class A231228 extends ConsecutiveStepPatternSequence {

  /** Construct the sequence. */
  public A231228() {
    super(0, 1, "UU", "UDD");
  }
}
