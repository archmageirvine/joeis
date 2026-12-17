package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009206 Expansion of e.g.f.: exp(sin(x))*x.
 * @author Sean A. Irvine
 */
public class A009206 extends EgfSequence {

  /** Construct the sequence. */
  public A009206() {
    super(0, "x*exp(sin(x))");
  }
}
