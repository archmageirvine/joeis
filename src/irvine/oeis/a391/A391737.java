package irvine.oeis.a391;

import irvine.oeis.base.CarrylessMultiplierSequence;

/**
 * A391737 Numbers k such that 25*k = A048720(25, k), where A048720 is carryless base-2 multiplication.
 * @author Gregory Morse
 */
public class A391737 extends CarrylessMultiplierSequence {

  /** Construct the sequence. */
  public A391737() {
    super(25, 25, false);
  }
}
