package irvine.oeis.a391;

import irvine.oeis.base.CarrylessMultiplierSequence;

/**
 * A391860 Numbers k such that 49*k = A048720(m, k) for some m, where A048720 is carryless base-2 multiplication.
 * @author Gregory Morse
 */
public class A391860 extends CarrylessMultiplierSequence {

  /** Construct the sequence. */
  public A391860() {
    super(49, 0, false);
  }
}
