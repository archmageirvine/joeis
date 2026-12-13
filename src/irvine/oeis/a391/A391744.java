package irvine.oeis.a391;

import irvine.oeis.base.CarrylessMultiplierSequence;

/**
 * A391744 Numbers k such that 9*k = A048720(m, k) for some m, where A048720 is carryless base-2 multiplication.
 * @author Gregory Morse
 */
public class A391744 extends CarrylessMultiplierSequence {

  /** Construct the sequence. */
  public A391744() {
    super(9, 0, false);
  }
}
