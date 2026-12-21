package irvine.oeis.a323;

import irvine.oeis.a301.A301435;

/**
 * A323319 G.f. A(x) satisfies: 1 = Sum_{n&gt;=0} ( (1+x)^n - 17*x*A(x) )^n * 8^n / 9^(n+1).
 * @author Gregory Morse
 */
public class A323319 extends A301435 {

  /** Construct the sequence. */
  public A323319() {
    super(8);
  }
}
