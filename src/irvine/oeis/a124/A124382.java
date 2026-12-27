package irvine.oeis.a124;

import irvine.math.z.Binomial;

/**
 * A124382 O.g.f.: A(x) = Sum_{n&gt;=0} x^n*Product_{k=0..n} (1 + k*(k+1)*(k+2)/6*x).
 * @author Gregory Morse
 */
public class A124382 extends A124380 {

  /** Construct the sequence. */
  public A124382() {
    super(k -> Binomial.binomial(k + 2L, 3), 1);
  }
}
