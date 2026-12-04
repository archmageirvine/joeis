package irvine.oeis.a332;

import irvine.oeis.transform.PrimeShiftStatisticSequence;

/**
 * A332818 a(n) = A108548(A003961(A332808(n))).
 * @author Gregory Morse
 */
public class A332818 extends PrimeShiftStatisticSequence {

  /** Construct the sequence. */
  public A332818() {
    super((f, g) -> g.product());
  }
}
