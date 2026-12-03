package irvine.oeis.a332;

import irvine.oeis.transform.PrimeShiftStatisticSequence;

/**
 * A332818 Shift prime factors by one place in the alternating prime order beginning 2, 3, 5, 7, 13, 11.
 * @author Gregory Morse
 */
public class A332818 extends PrimeShiftStatisticSequence {

  /** Construct the sequence. */
  public A332818() {
    super((f, g) -> g.product());
  }
}
