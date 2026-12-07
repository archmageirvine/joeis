package irvine.oeis.a246;

import irvine.oeis.ConsecutiveStepPatternSequence;

/**
 * A246247 Number of permutations of [n] with exactly two occurrences of the consecutive step pattern up, down, down.
 * @author Gregory Morse
 */
public class A246247 extends ConsecutiveStepPatternSequence {

  /** Construct the sequence. */
  public A246247() {
    super(7, 2, "UDD");
  }
}
