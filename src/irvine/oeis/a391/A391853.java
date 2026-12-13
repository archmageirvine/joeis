package irvine.oeis.a391;

import irvine.oeis.base.CarrylessMultiplierSequence;

/**
 * A391853 Odd numbers k such that 17*k = A048720(m, k) for some m, where A048720 is carryless base-2 multiplication.
 * @author Gregory Morse
 */
public class A391853 extends CarrylessMultiplierSequence {

  /** Construct the sequence. */
  public A391853() {
    super(17, 0, true);
  }
}
