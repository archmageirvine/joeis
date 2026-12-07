package irvine.oeis.a246;

import irvine.oeis.ConsecutiveStepPatternSequence;

/**
 * A246250 Number of permutations of [n] with exactly five occurrences of the consecutive step pattern up, down, down.
 * @author Gregory Morse
 */
public class A246250 extends ConsecutiveStepPatternSequence {

  /** Construct the sequence. */
  public A246250() {
    super(16, 5, "UDD");
  }
}
