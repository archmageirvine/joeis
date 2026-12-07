package irvine.oeis.a227;

import irvine.oeis.ConsecutiveStepPatternSequence;

/**
 * A227883 Number of permutations of [n] with exactly one occurrence of the consecutive step pattern up, down, up.
 * @author Gregory Morse
 */
public class A227883 extends ConsecutiveStepPatternSequence {

  /** Construct the sequence. */
  public A227883() {
    super(0, 1, "UDU");
  }
}
