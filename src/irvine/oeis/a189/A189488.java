package irvine.oeis.a189;

import irvine.oeis.gf.EgfSequence;

/**
 * A189488 Expansion of e.g.f. exp(x*exp(x)+x^2*exp(2*x)+x^3*exp(3*x)).
 *
 * E.g.f.: exp(x*exp(x)+x^2*exp(2*x)+x^3*exp(3*x))
 * @author Georg Fischer
 */
public class A189488 extends EgfSequence {

  /** Construct the sequence. */
  public A189488() {
    super(0, "exp((((x*exp(x))+((x^2)*exp((2*x))))+((x^3)*exp((3*x)))))");
  }
}
