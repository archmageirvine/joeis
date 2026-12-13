package irvine.oeis.a391;

import irvine.oeis.base.CarrylessMultiplierSequence;

/**
 * A391584 Odd numbers k such that 3*k = A048720(m,k) for some m, where A048720 is carryless base-2 multiplication.
 * @author Gregory Morse
 */
public class A391584 extends CarrylessMultiplierSequence {

  /** Construct the sequence. */
  public A391584() {
    super(3, 0, true);
  }
}
