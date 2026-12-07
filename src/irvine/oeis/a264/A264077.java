package irvine.oeis.a264;

import irvine.oeis.ConsecutiveStepPatternSequence;

/**
 * A264077 Number of permutations of [n] with exactly two (possibly overlapping) occurrences of the consecutive step pattern up, down, up, down.
 * @author Gregory Morse
 */
public class A264077 extends ConsecutiveStepPatternSequence {

  /** Construct the sequence. */
  public A264077() {
    super(7, 2, "UDUD");
  }
}
