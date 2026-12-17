package irvine.oeis.a060;

import irvine.oeis.gf.EgfSequence;

/**
 * A060907 E.g.f.: exp(x*exp(x) + 1/2*x^2*exp(x)^2 + 1/4*x^4*exp(x)^4).
 *
 * E.g.f.: exp(x*exp(x) + 1/2*x^2*exp(x)^2 + 1/4*x^4*exp(x)^4)
 * @author Georg Fischer
 */
public class A060907 extends EgfSequence {

  /** Construct the sequence. */
  public A060907() {
    super(0, "exp((((x*exp(x))+(((1/2)*(x^2))*(exp(x)^2)))+(((1/4)*(x^4))*(exp(x)^4))))");
  }
}
