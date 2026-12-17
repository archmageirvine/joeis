package irvine.oeis.a184;

import irvine.oeis.gf.EgfSequence;

/**
 * A184947 Expansion of e.g.f. exp(x)*(1-x)^(-x).
 *
 * E.g.f.: exp(x)*(1-x)^(-x)
 * @author Georg Fischer
 */
public class A184947 extends EgfSequence {

  /** Construct the sequence. */
  public A184947() {
    super(0, "exp(x)*exp((log((1-x))*(-x)))");
  }
}
