package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009174 Expansion of e.g.f.: cosh(x)*cos(log(1+x)).
 * @author Sean A. Irvine
 */
public class A009174 extends EgfSequence {

  /** Construct the sequence. */
  public A009174() {
    super(0, "cosh(x)*cos(log(1+x))");
  }
}
