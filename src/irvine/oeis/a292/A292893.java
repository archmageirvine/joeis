package irvine.oeis.a292;

import irvine.oeis.gf.EgfSequence;

/**
 * A292893 Expansion of e.g.f. exp(x * (1 - exp(x))).
 *
 * E.g.f.: exp(x * (1 - exp(x)))
 * @author Georg Fischer
 */
public class A292893 extends EgfSequence {

  /** Construct the sequence. */
  public A292893() {
    super(0, "exp((x*(1-exp(x))))");
  }
}
