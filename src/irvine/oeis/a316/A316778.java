package irvine.oeis.a316;

import irvine.oeis.gf.EgfSequence;

/**
 * A316778 a(n) = exp(-1/2) * Sum_{k&gt;=0} H_n(k) / (k!*2^k), where H_n(x) is n-th Hermite polynomial.
 *
 * E.g.f.: exp(exp(2*x)/2 - x^2 - 1/2)
 * @author Georg Fischer
 */
public class A316778 extends EgfSequence {

  /** Construct the sequence. */
  public A316778() {
    super(0, "exp((((exp((2*x))/2)-(x^2))-(1/2)))");
  }
}
