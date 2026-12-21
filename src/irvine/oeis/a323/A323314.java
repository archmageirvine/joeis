package irvine.oeis.a323;

import irvine.oeis.a301.A301435;

/**
 * A323314 G.f. A(x) satisfies: 1 = Sum_{n&gt;=0} ( (1+x)^n - 7*x*A(x) )^n * 3^n / 4^(n+1).
 * @author Gregory Morse
 */
public class A323314 extends A301435 {

  /** Construct the sequence. */
  public A323314() {
    super(3);
  }
}
