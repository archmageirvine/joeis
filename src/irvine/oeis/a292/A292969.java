package irvine.oeis.a292;

import irvine.oeis.gf.EgfSequence;

/**
 * A292969 Expansion of e.g.f. exp(x^4 * exp(-x)).
 *
 * E.g.f.: exp(x^4 * exp(-x))
 * @author Georg Fischer
 */
public class A292969 extends EgfSequence {

  /** Construct the sequence. */
  public A292969() {
    super(0, "exp(((x^4)*exp((-x))))");
  }
}
