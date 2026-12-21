package irvine.oeis.a323;

import irvine.oeis.a301.A301435;

/**
 * A323316 G.f. A(x) satisfies: 1 = Sum_{n&gt;=0} ( (1+x)^n - 11*x*A(x) )^n * 5^n / 6^(n+1).
 * @author Gregory Morse
 */
public class A323316 extends A301435 {

  /** Construct the sequence. */
  public A323316() {
    super(5);
  }
}
