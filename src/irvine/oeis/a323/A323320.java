package irvine.oeis.a323;

import irvine.oeis.a301.A301435;

/**
 * A323320 G.f. A(x) satisfies: 1 = Sum_{n&gt;=0} ( (1+x)^n - 19*x*A(x) )^n * 9^n / 10^(n+1).
 * @author Gregory Morse
 */
public class A323320 extends A301435 {

  /** Construct the sequence. */
  public A323320() {
    super(9);
  }
}
