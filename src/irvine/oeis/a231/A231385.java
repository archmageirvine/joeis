package irvine.oeis.a231;

import irvine.oeis.ConsecutiveStepPatternSequence;

/**
 * A231385 Number of permutations of [n] avoiding simultaneously consecutive step patterns UUD, UDU, DUU (U=up, D=down).
 * @author Gregory Morse
 */
public class A231385 extends ConsecutiveStepPatternSequence {

  /** Construct the sequence. */
  public A231385() {
    super(0, 0, "UUD", "UDU", "DUU");
  }
}
