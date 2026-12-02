package irvine.oeis.a228;

import irvine.oeis.ConsecutiveStepPatternSequence;

/**
 * A228408 Number of permutations of [n] with exactly two (possibly overlapping) occurrences of some of the consecutive step patterns UUD, UDU, DUU (U=up, D=down).
 * @author Gregory Morse
 */
public class A228408 extends ConsecutiveStepPatternSequence {

  /** Construct the sequence. */
  public A228408() {
    super(0, 2, "UUD", "UDU", "DUU");
  }
}
