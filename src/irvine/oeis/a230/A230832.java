package irvine.oeis.a230;

import irvine.oeis.ConsecutiveStepPatternSequence;

/**
 * A230832 Number of permutations of [n] with exactly one occurrence of the consecutive step pattern up, down, up, down.
 * @author Gregory Morse
 */
public class A230832 extends ConsecutiveStepPatternSequence {

  /** Construct the sequence. */
  public A230832() {
    super(0, 1, "UDUD");
  }
}
