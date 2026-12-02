package irvine.oeis.a246;

import irvine.oeis.ConsecutiveStepPatternSequence;

/**
 * A246254 Number of permutations of [n] with exactly nine occurrences of the consecutive step pattern up, down, down.
 * @author Gregory Morse
 */
public class A246254 extends ConsecutiveStepPatternSequence {

  /** Construct the sequence. */
  public A246254() {
    super(28, 9, "UDD");
  }
}
