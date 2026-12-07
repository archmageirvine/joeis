package irvine.oeis.a231;

import irvine.oeis.ConsecutiveStepPatternSequence;

/**
 * A231386 Number of permutations of [n] with exactly one occurrence of one of the consecutive step patterns UUD, UDU, DUU (U=up, D=down).
 * @author Gregory Morse
 */
public class A231386 extends ConsecutiveStepPatternSequence {

  /** Construct the sequence. */
  public A231386() {
    super(0, 1, "UUD", "UDU", "DUU");
  }
}
