package irvine.oeis.a343;

import irvine.oeis.gf.EgfSequence;

/**
 * A343710 a(n) = 1 + 4 * Sum_{k=0..n-1} binomial(n,k) * (n-k-1)! * a(k).
 *
 * E.g.f.: exp(x) / (1 + 4 * log(1 - x))
 * @author Georg Fischer
 */
public class A343710 extends EgfSequence {

  /** Construct the sequence. */
  public A343710() {
    super(0, "exp(x)/(1+(4*log((1-x))))");
  }
}
