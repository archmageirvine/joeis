package irvine.oeis.a303;

import irvine.oeis.a301.A301435;

/**
 * A303288 G.f. A(x) satisfies: 1 = Sum_{n&gt;=0} ( (1+x)^n - 5*x*A(x) )^n * 2^n / 3^(n+1).
 * @author Gregory Morse
 */
public class A303288 extends A301435 {

  /** Construct the sequence. */
  public A303288() {
    super(2);
  }
}
