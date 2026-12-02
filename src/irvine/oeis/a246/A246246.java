package irvine.oeis.a246;

import irvine.oeis.ConsecutiveStepPatternSequence;

/**
 * A246246 Number of permutations of [n] with exactly one occurrence of the consecutive step pattern up, down, down.
 * @author Gregory Morse
 */
public class A246246 extends ConsecutiveStepPatternSequence {

  /** Construct the sequence. */
  public A246246() {
    super(4, 1, "UDD");
  }
}
