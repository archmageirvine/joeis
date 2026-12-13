package irvine.oeis.a391;

import irvine.oeis.base.CarrylessMultiplierSequence;

/**
 * A391858 Numbers k such that 25*k = A048720(m, k) for some m, where A048720 is carryless base-2 multiplication.
 * @author Gregory Morse
 */
public class A391858 extends CarrylessMultiplierSequence {

  /** Construct the sequence. */
  public A391858() {
    super(25, 0, false);
  }
}
