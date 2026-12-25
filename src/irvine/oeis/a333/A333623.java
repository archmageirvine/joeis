package irvine.oeis.a333;

import irvine.oeis.transform.DivisorDigitSumDivisibility;
import irvine.oeis.transform.PrimorialDigits;

/**
 * A333623 Numbers k such that k is divisible by the sum of digits of all the divisors of k in primorial base (A319715).
 * @author Gregory Morse
 */
public class A333623 extends DivisorDigitSumDivisibility {

  /** Construct the sequence. */
  public A333623() {
    super(PrimorialDigits::sum);
  }
}
