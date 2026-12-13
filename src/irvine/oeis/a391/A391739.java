package irvine.oeis.a391;

import irvine.oeis.base.CarrylessMultiplierSequence;

/**
 * A391739 Numbers k such that 25*k = A048720(57, k), where A048720 is carryless base-2 multiplication.
 * @author Gregory Morse
 */
public class A391739 extends CarrylessMultiplierSequence {

  /** Construct the sequence. */
  public A391739() {
    super(25, 57, false);
  }
}
