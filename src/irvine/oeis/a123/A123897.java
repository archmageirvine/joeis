package irvine.oeis.a123;

import irvine.oeis.gf.EgfSequence;

/**
 * A123897 Expansion of e.g.f.: exp(2*(exp(exp(x)-1)-1)/(2-exp(exp(x)-1))).
 *
 * E.g.f.: exp(2*(exp(exp(x)-1)-1)/(2-exp(exp(x)-1)))
 * @author Georg Fischer
 */
public class A123897 extends EgfSequence {

  /** Construct the sequence. */
  public A123897() {
    super(0, "exp(((2*(exp((exp(x)-1))-1))/(2-exp((exp(x)-1)))))");
  }
}
