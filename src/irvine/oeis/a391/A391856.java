package irvine.oeis.a391;

import irvine.oeis.base.CarrylessMultiplierSequence;

/**
 * A391856 Numbers k such that 21*k = A048720(m, k) for some m, where A048720 is carryless base-2 multiplication.
 * @author Gregory Morse
 */
public class A391856 extends CarrylessMultiplierSequence {

  /** Construct the sequence. */
  public A391856() {
    super(21, 0, false);
  }
}
