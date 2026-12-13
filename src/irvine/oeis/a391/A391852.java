package irvine.oeis.a391;

import irvine.oeis.base.CarrylessMultiplierSequence;

/**
 * A391852 Numbers k such that 17*k = A048720(m, k) for some m, where A048720 is carryless base-2 multiplication.
 * @author Gregory Morse
 */
public class A391852 extends CarrylessMultiplierSequence {

  /** Construct the sequence. */
  public A391852() {
    super(17, 0, false);
  }
}
