package irvine.oeis.a292;

import irvine.oeis.gf.EgfSequence;

/**
 * A292951 Expansion of e.g.f. exp(x^2 * (1 - exp(x))).
 *
 * E.g.f.: exp(x^2 * (1 - exp(x)))
 * @author Georg Fischer
 */
public class A292951 extends EgfSequence {

  /** Construct the sequence. */
  public A292951() {
    super(0, "exp(((x^2)*(1-exp(x))))");
  }
}
