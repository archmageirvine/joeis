package irvine.oeis.a323;

import irvine.oeis.a301.A301435;

/**
 * A323321 G.f. A(x) satisfies: 1 = Sum_{n&gt;=0} ( (1+x)^n - 21*x*A(x) )^n * 10^n / 11^(n+1).
 * @author Gregory Morse
 */
public class A323321 extends A301435 {

  /** Construct the sequence. */
  public A323321() {
    super(10);
  }
}
