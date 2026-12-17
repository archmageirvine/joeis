package irvine.oeis.a292;

import irvine.oeis.gf.EgfSequence;

/**
 * A292891 Expansion of e.g.f. exp(x^3 * (exp(x) - 1)).
 *
 * E.g.f.: exp(x^3 * (exp(x) - 1))
 * @author Georg Fischer
 */
public class A292891 extends EgfSequence {

  /** Construct the sequence. */
  public A292891() {
    super(0, "exp(((x^3)*(exp(x)-1)))");
  }
}
