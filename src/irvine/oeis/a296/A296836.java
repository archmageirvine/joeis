package irvine.oeis.a296;

import irvine.oeis.gf.EgfSequence;

/**
 * A296836 Expansion of e.g.f. exp(x*tanh(x/2)) (even powers only).
 *
 * E.g.f.: exp(x*tanh(x/2)), even powers
 * @author Georg Fischer
 */
public class A296836 extends EgfSequence {

  /** Construct the sequence. */
  public A296836() {
    super(0, 2, "exp((x*tanh((x/2))))");
  }
}
