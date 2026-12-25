package irvine.oeis.a333;

import irvine.oeis.transform.DivisorDigitSumDivisibility;
import irvine.oeis.transform.FactorialDigitArithmetic;

/**
 * A333622 Numbers k such that k is divisible by the sum of digits of all the divisors of k in factorial base (A319712).
 * @author Gregory Morse
 */
public class A333622 extends DivisorDigitSumDivisibility {

  /** Construct the sequence. */
  public A333622() {
    super(FactorialDigitArithmetic::sum);
  }
}
