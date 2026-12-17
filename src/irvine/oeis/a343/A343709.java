package irvine.oeis.a343;

import irvine.oeis.gf.EgfSequence;

/**
 * A343709 a(n) = 1 + 3 * Sum_{k=0..n-1} binomial(n,k) * (n-k-1)! * a(k).
 *
 * E.g.f.: exp(x) / (1 + 3 * log(1 - x))
 * @author Georg Fischer
 */
public class A343709 extends EgfSequence {

  /** Construct the sequence. */
  public A343709() {
    super(0, "exp(x)/(1+(3*log((1-x))))");
  }
}
