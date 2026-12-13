package irvine.oeis.a391;

import irvine.oeis.base.CarrylessMultiplierSequence;

/**
 * A391849 Odd numbers k such that 13*k = A048720(m, k) for some m, where A048720 is carryless base-2 multiplication.
 * @author Gregory Morse
 */
public class A391849 extends CarrylessMultiplierSequence {

  /** Construct the sequence. */
  public A391849() {
    super(13, 0, true);
  }
}
