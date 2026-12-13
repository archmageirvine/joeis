package irvine.oeis.a391;

import irvine.oeis.base.CarrylessMultiplierSequence;

/**
 * A391745 Odd numbers k such that 9*k = A048720(m, k) for some m, where A048720 is carryless base-2 multiplication.
 * @author Gregory Morse
 */
public class A391745 extends CarrylessMultiplierSequence {

  /** Construct the sequence. */
  public A391745() {
    super(9, 0, true);
  }
}
