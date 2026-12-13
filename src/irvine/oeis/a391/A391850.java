package irvine.oeis.a391;

import irvine.oeis.base.CarrylessMultiplierSequence;

/**
 * A391850 Numbers k such that 15*k = A048720(m, k) for some m, where A048720 is carryless base-2 multiplication.
 * @author Gregory Morse
 */
public class A391850 extends CarrylessMultiplierSequence {

  /** Construct the sequence. */
  public A391850() {
    super(15, 0, false);
  }
}
