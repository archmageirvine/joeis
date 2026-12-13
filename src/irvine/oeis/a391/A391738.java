package irvine.oeis.a391;

import irvine.oeis.base.CarrylessMultiplierSequence;

/**
 * A391738 Numbers k such that 25*k = A048720(41, k), where A048720 is carryless base-2 multiplication.
 * @author Gregory Morse
 */
public class A391738 extends CarrylessMultiplierSequence {

  /** Construct the sequence. */
  public A391738() {
    super(25, 41, false);
  }
}
