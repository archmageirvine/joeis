package irvine.oeis.a199;

import irvine.math.z.Binomial;
import irvine.oeis.gf.DilatedExponentialSequence;

/**
 * A199137 G.f. satisfies: A(x) = exp( Sum_{n&gt;=1} C(2*n,n)/2 * A(x^n) * x^n/n ).
 * @author Gregory Morse
 */
public class A199137 extends DilatedExponentialSequence {

  /** Construct the sequence. */
  public A199137() {
    super(0, 1, 1, false, Substitution.IDENTITY, k -> Binomial.binomial(2 * k, k).divide2());
  }
}
