package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009176 Expansion of e.g.f.: cosh(x)*cos(tan(x)).
 * @author Sean A. Irvine
 */
public class A009176 extends EgfSequence {

  /** Construct the sequence. */
  public A009176() {
    super(0, 2, "cosh(x)*cos(tan(x))");
  }
}
