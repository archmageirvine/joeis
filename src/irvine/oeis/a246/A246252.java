package irvine.oeis.a246;

import irvine.oeis.ConsecutiveStepPatternSequence;

/**
 * A246252 Number of permutations of [n] with exactly seven occurrences of the consecutive step pattern up, down, down.
 * @author Gregory Morse
 */
public class A246252 extends ConsecutiveStepPatternSequence {

  /** Construct the sequence. */
  public A246252() {
    super(22, 7, "UDD");
  }
}
