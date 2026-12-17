package irvine.oeis.a123;

import irvine.oeis.gf.EgfSequence;

/**
 * A123898 Expansion of e.g.f.: exp(2*(exp(exp(x/(1-x)) -1) -1)/(2 - exp(exp(x/(1-x) ) -1 ))).
 *
 * E.g.f.: exp(2*(exp(exp(x/(1-x)) -1) -1)/(2 - exp(exp(x/(1-x) ) -1 )))
 * @author Georg Fischer
 */
public class A123898 extends EgfSequence {

  /** Construct the sequence. */
  public A123898() {
    super(0, "exp(((2*(exp((exp((x/(1-x)))-1))-1))/(2-exp((exp((x/(1-x)))-1)))))");
  }
}
