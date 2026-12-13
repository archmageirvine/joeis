package irvine.oeis.a115;

import irvine.oeis.base.CarrylessMultiplierSequence;

/**
 * A115770 Numbers k such that 7*k = A048720(11,k), where A048720 is carryless base-2 multiplication.
 * @author Gregory Morse
 */
public class A115770 extends CarrylessMultiplierSequence {

  /** Construct the sequence. */
  public A115770() {
    super(7, 11, false);
  }
}
