package irvine.oeis.a295;

import irvine.oeis.gf.EgfSequence;

/**
 * A295238 Expansion of e.g.f. 2/(1 + sqrt(1 - 4*x*exp(x))).
 *
 * E.g.f.: 2/(1 + sqrt(1 - 4*x*exp(x)))
 * @author Georg Fischer
 */
public class A295238 extends EgfSequence {

  /** Construct the sequence. */
  public A295238() {
    super(0, "2/(1+sqrt((1-((4*x)*exp(x)))))");
  }
}
