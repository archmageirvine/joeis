package irvine.oeis.a246;

import irvine.oeis.ConsecutiveStepPatternSequence;

/**
 * A246253 Number of permutations of [n] with exactly eight occurrences of the consecutive step pattern up, down, down.
 * @author Gregory Morse
 */
public class A246253 extends ConsecutiveStepPatternSequence {

  /** Construct the sequence. */
  public A246253() {
    super(25, 8, "UDD");
  }
}
