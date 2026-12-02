package irvine.oeis.a246;

import irvine.oeis.ConsecutiveStepPatternSequence;

/**
 * A246248 Number of permutations of [n] with exactly three occurrences of the consecutive step pattern up, down, down.
 * @author Gregory Morse
 */
public class A246248 extends ConsecutiveStepPatternSequence {

  /** Construct the sequence. */
  public A246248() {
    super(10, 3, "UDD");
  }
}
