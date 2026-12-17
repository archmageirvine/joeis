package irvine.oeis.a288;

import irvine.oeis.gf.EgfSequence;

/**
 * A288270 E.g.f.: exp(Sum_{k&gt;=1} (k-1)^2*x^k).
 *
 * E.g.f.: exp(x^2*(1 + x)/(1 - x)^3)
 * @author Georg Fischer
 */
public class A288270 extends EgfSequence {

  /** Construct the sequence. */
  public A288270() {
    super(0, "exp((((x^2)*(1+x))/((1-x)^3)))");
  }
}
