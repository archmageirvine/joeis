package irvine.oeis.a391;

import irvine.oeis.base.CarrylessMultiplierSequence;

/**
 * A391855 Odd numbers k such that 19*k = A048720(m, k) for some m, where A048720 is carryless base-2 multiplication.
 * @author Gregory Morse
 */
public class A391855 extends CarrylessMultiplierSequence {

  /** Construct the sequence. */
  public A391855() {
    super(19, 0, true);
  }
}
