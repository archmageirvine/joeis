package irvine.oeis.a391;

import irvine.oeis.base.CarrylessMultiplierSequence;

/**
 * A391859 Odd numbers k such that 25*k = A048720(m, k) for some m, where A048720 is carryless base-2 multiplication.
 * @author Gregory Morse
 */
public class A391859 extends CarrylessMultiplierSequence {

  /** Construct the sequence. */
  public A391859() {
    super(25, 0, true);
  }
}
