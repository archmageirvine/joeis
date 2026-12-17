package irvine.oeis.a343;

import irvine.oeis.gf.EgfSequence;

/**
 * A343707 a(n) = 1 + 2 * Sum_{k=0..n-1} binomial(n,k) * (n-k-1)! * a(k).
 *
 * E.g.f.: exp(x) / (1 + 2 * log(1 - x))
 * @author Georg Fischer
 */
public class A343707 extends EgfSequence {

  /** Construct the sequence. */
  public A343707() {
    super(0, "exp(x)/(1+(2*log((1-x))))");
  }
}
