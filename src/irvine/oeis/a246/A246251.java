package irvine.oeis.a246;

import irvine.oeis.ConsecutiveStepPatternSequence;

/**
 * A246251 Number of permutations of [n] with exactly six occurrences of the consecutive step pattern up, down, down.
 * @author Gregory Morse
 */
public class A246251 extends ConsecutiveStepPatternSequence {

  /** Construct the sequence. */
  public A246251() {
    super(19, 6, "UDD");
  }
}
