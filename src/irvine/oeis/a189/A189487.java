package irvine.oeis.a189;

import irvine.oeis.gf.EgfSequence;

/**
 * A189487 Expansion of e.g.f. exp(x*exp(x) + x^2*exp(2*x)).
 *
 * E.g.f.: exp(x*exp(x)+x^2*exp(2*x))
 * @author Georg Fischer
 */
public class A189487 extends EgfSequence {

  /** Construct the sequence. */
  public A189487() {
    super(0, "exp(((x*exp(x))+((x^2)*exp((2*x)))))");
  }
}
