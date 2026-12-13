package irvine.oeis.a391;

import irvine.oeis.base.CarrylessMultiplierSequence;

/**
 * A391743 Odd numbers k such that 7*k = A048720(m, k) for some m, where A048720 is carryless base-2 multiplication.
 * @author Gregory Morse
 */
public class A391743 extends CarrylessMultiplierSequence {

  /** Construct the sequence. */
  public A391743() {
    super(7, 0, true);
  }
}
