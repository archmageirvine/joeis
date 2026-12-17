package irvine.oeis.a007;

import irvine.oeis.gf.EgfSequence;

/**
 * A007115 Expansion of e.g.f. (1 - x - x^2)^x.
 * @author Sean A. Irvine
 */
public class A007115 extends EgfSequence {

  /** Construct the sequence. */
  public A007115() {
    super(0, "exp(x*log(1-x-x^2))");
  }
}
