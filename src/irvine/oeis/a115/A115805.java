package irvine.oeis.a115;

import irvine.oeis.base.CarrylessMultiplierSequence;

/**
 * A115805 Numbers k such that 13*k = A048720(29,k), where A048720 is carryless base-2 multiplication.
 * @author Gregory Morse
 */
public class A115805 extends CarrylessMultiplierSequence {

  /** Construct the sequence. */
  public A115805() {
    super(13, 29, false);
  }
}
