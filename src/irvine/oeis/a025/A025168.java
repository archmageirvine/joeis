package irvine.oeis.a025;

import irvine.oeis.gf.EgfSequence;

/**
 * A025168 Expansion of e.g.f.: exp(x/(1-2*x)).
 * @author Sean A. Irvine
 */
public class A025168 extends EgfSequence {

  /** Construct the sequence. */
  public A025168() {
    super(0, "exp(x/(1-2*x))");
  }
}
