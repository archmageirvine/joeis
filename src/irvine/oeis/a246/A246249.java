package irvine.oeis.a246;

import irvine.oeis.ConsecutiveStepPatternSequence;

/**
 * A246249 Number of permutations of [n] with exactly four occurrences of the consecutive step pattern up, down, down.
 * @author Gregory Morse
 */
public class A246249 extends ConsecutiveStepPatternSequence {

  /** Construct the sequence. */
  public A246249() {
    super(13, 4, "UDD");
  }
}
