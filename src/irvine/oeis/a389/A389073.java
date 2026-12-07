package irvine.oeis.a389;

import irvine.oeis.transform.PrimeShiftStatisticSequence;

/**
 * A389073 a(n) = sigma(A332818(n)), where sigma is the sum of divisors, and A332818(n) = A108548(A003961(A332808(n))) [a special prime shift].
 * A108548(A003961(A332808(n))) [a special prime shift].
 * @author Gregory Morse
 */
public class A389073 extends PrimeShiftStatisticSequence {

  /** Construct the sequence. */
  public A389073() {
    super((f, g) -> g.sigma());
  }
}
