package irvine.oeis.a115;

import irvine.oeis.base.CarrylessMultiplierSequence;

/**
 * A115803 Numbers k such that 11*k = A048720(31,k), where A048720 is carryless base-2 multiplication.
 * @author Gregory Morse
 */
public class A115803 extends CarrylessMultiplierSequence {

  /** Construct the sequence. */
  public A115803() {
    super(11, 31, false);
  }
}
