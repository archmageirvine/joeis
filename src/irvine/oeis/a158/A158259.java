package irvine.oeis.a158;

import irvine.math.z.Binomial;

/**
 * A158259 L.g.f.: exp(Sum_{n&gt;=1} a(n)*x^n/n) = 1 + x*exp(Sum_{n&gt;=1} C(2n-1,n)*a(n)*x^n/n) where C(2n-1,n) = A001700(n-1).
 * @author Gregory Morse
 */
public class A158259 extends A158258 {

  /** Construct the sequence. */
  public A158259() {
    super(n -> Binomial.binomial(2L * n - 1, n));
  }
}
