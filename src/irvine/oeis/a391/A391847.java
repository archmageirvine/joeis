package irvine.oeis.a391;

import irvine.oeis.base.CarrylessMultiplierSequence;

/**
 * A391847 Odd numbers k such that 11*k = A048720(m, k) for some m, where A048720 is carryless base-2 multiplication.
 * @author Gregory Morse
 */
public class A391847 extends CarrylessMultiplierSequence {

  /** Construct the sequence. */
  public A391847() {
    super(11, 0, true);
  }
}
