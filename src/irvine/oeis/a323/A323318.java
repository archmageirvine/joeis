package irvine.oeis.a323;

import irvine.oeis.a301.A301435;

/**
 * A323318 G.f. A(x) satisfies: 1 = Sum_{n&gt;=0} ( (1+x)^n - 15*x*A(x) )^n * 7^n / 8^(n+1).
 * @author Gregory Morse
 */
public class A323318 extends A301435 {

  /** Construct the sequence. */
  public A323318() {
    super(7);
  }
}
