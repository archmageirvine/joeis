package irvine.oeis.a391;

import irvine.oeis.base.CarrylessMultiplierSequence;

/**
 * A391846 Numbers k such that 11*k = A048720(m, k) for some m, where A048720 is carryless base-2 multiplication.
 * @author Gregory Morse
 */
public class A391846 extends CarrylessMultiplierSequence {

  /** Construct the sequence. */
  public A391846() {
    super(11, 0, false);
  }
}
