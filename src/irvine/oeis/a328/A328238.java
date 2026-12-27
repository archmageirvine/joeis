package irvine.oeis.a328;

import irvine.oeis.transform.ArithmeticDerivativeDivisibility;

/**
 * A328238 Quotient A003415(n*m)/A003415(n) for the least m &gt; 1 for which such a quotient is an integer. Here A003415(x) is the arithmetic derivative of x.
 * @author Gregory Morse
 */
public class A328238 extends ArithmeticDerivativeDivisibility {

  /** Construct the sequence. */
  public A328238() {
    super(true, true);
  }
}
