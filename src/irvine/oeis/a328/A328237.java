package irvine.oeis.a328;

import irvine.oeis.transform.ArithmeticDerivativeDivisibility;

/**
 * A328237 Quotient A003415(n+k)/A003415(n) for the least k &gt; 0 for which such a quotient is an integer. Here A003415(x) is the arithmetic derivative of x.
 * @author Gregory Morse
 */
public class A328237 extends ArithmeticDerivativeDivisibility {

  /** Construct the sequence. */
  public A328237() {
    super(false, true);
  }
}
