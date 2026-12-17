package irvine.oeis.a101;

import irvine.oeis.gf.EgfSequence;

/**
 * A101054 Expansion of e.g.f. exp(exp(x)-1)/(1-x)^2.
 *
 * E.g.f.: exp(exp(x)-1)/(1-x)^2
 * @author Georg Fischer
 */
public class A101054 extends EgfSequence {

  /** Construct the sequence. */
  public A101054() {
    super(0, "exp((exp(x)-1))/((1-x)^2)");
  }
}
