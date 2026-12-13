package irvine.oeis.a115;

import irvine.oeis.base.CarrylessMultiplierSequence;

/**
 * A115801 Numbers k such that 9*k = A048720(25,k), where A048720 is carryless base-2 multiplication.
 * @author Gregory Morse
 */
public class A115801 extends CarrylessMultiplierSequence {

  /** Construct the sequence. */
  public A115801() {
    super(9, 25, false);
  }
}
