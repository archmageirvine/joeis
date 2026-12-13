package irvine.oeis.a391;

import irvine.oeis.base.CarrylessMultiplierSequence;

/**
 * A391740 Numbers k such that 5*k = A048720(m, k) for some m, where A048720 is carryless base-2 multiplication.
 * @author Gregory Morse
 */
public class A391740 extends CarrylessMultiplierSequence {

  /** Construct the sequence. */
  public A391740() {
    super(5, 0, false);
  }
}
