package irvine.oeis.a391;

import irvine.oeis.base.CarrylessMultiplierSequence;

/**
 * A391742 Numbers k such that 7*k = A048720(m, k) for some m, where A048720 is carryless base-2 multiplication.
 * @author Gregory Morse
 */
public class A391742 extends CarrylessMultiplierSequence {

  /** Construct the sequence. */
  public A391742() {
    super(7, 0, false);
  }
}
