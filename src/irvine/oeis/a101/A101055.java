package irvine.oeis.a101;

import irvine.oeis.gf.EgfSequence;

/**
 * A101055 Expansion of e.g.f. exp(exp(x)-1)/(1-x)^3.
 *
 * E.g.f.: exp(exp(x)-1)/(1-x)^3
 * @author Georg Fischer
 */
public class A101055 extends EgfSequence {

  /** Construct the sequence. */
  public A101055() {
    super(0, "exp((exp(x)-1))/((1-x)^3)");
  }
}
