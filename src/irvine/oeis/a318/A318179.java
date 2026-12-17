package irvine.oeis.a318;

import irvine.oeis.gf.EgfSequence;

/**
 * A318179 Expansion of e.g.f. exp((1 - exp(-4*x))/4).
 *
 * E.g.f.: exp((1 - exp(-4*x))/4)
 * @author Georg Fischer
 */
public class A318179 extends EgfSequence {

  /** Construct the sequence. */
  public A318179() {
    super(0, "exp(((1-exp((-(4*x))))/4))");
  }
}
