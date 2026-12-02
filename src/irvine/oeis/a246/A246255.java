package irvine.oeis.a246;

import irvine.oeis.ConsecutiveStepPatternSequence;

/**
 * A246255 Number of permutations of [n] with exactly ten occurrences of the consecutive step pattern up, down, down.
 * @author Gregory Morse
 */
public class A246255 extends ConsecutiveStepPatternSequence {

  /** Construct the sequence. */
  public A246255() {
    super(31, 10, "UDD");
  }
}
