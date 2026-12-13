package irvine.oeis.a391;

import irvine.oeis.base.CarrylessMultiplierSequence;

/**
 * A391857 Odd numbers k such that 21*k = A048720(m, k) for some m, where A048720 is carryless base-2 multiplication.
 * @author Gregory Morse
 */
public class A391857 extends CarrylessMultiplierSequence {

  /** Construct the sequence. */
  public A391857() {
    super(21, 0, true);
  }
}
