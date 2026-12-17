package irvine.oeis.a317;

import irvine.oeis.gf.EgfSequence;

/**
 * A317996 Expansion of e.g.f. exp((1 - exp(-3*x))/3).
 *
 * E.g.f.: exp((1 - exp(-3*x))/3)
 * @author Georg Fischer
 */
public class A317996 extends EgfSequence {

  /** Construct the sequence. */
  public A317996() {
    super(0, "exp(((1-exp((-(3*x))))/3))");
  }
}
