package irvine.oeis.a391;

import irvine.oeis.base.CarrylessMultiplierSequence;

/**
 * A391848 Numbers k such that 13*k = A048720(m, k) for some m, where A048720 is carryless base-2 multiplication.
 * @author Gregory Morse
 */
public class A391848 extends CarrylessMultiplierSequence {

  /** Construct the sequence. */
  public A391848() {
    super(13, 0, false);
  }
}
