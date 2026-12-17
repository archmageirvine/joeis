package irvine.oeis.a296;

import irvine.oeis.gf.EgfSequence;

/**
 * A296788 Expansion of e.g.f. exp(x*arcsinh(x)) (even powers only).
 *
 * E.g.f.: exp(x*arcsinh(x)), even powers
 * @author Georg Fischer
 */
public class A296788 extends EgfSequence {

  /** Construct the sequence. */
  public A296788() {
    super(0, 2, "exp((x*asinh(x)))");
  }
}
