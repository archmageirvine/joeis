package irvine.oeis.a277;

import irvine.oeis.gf.EgfSequence;

/**
 * A277381 a(n) = exp(-1) * Sum_{k&gt;=0} H_n(k)/k!, where H_n(x) is n-th Hermite polynomial.
 *
 * E.g.f.: exp(exp(2*x)-x^2-1)
 * @author Georg Fischer
 */
public class A277381 extends EgfSequence {

  /** Construct the sequence. */
  public A277381() {
    super(0, "exp(((exp((2*x))-(x^2))-1))");
  }
}
