package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009186 Expansion of e.g.f.: cosh(x)/exp(tan(x)).
 * @author Sean A. Irvine
 */
public class A009186 extends EgfSequence {

  /** Construct the sequence. */
  public A009186() {
    super(0, "cosh(x)/exp(tan(x))");
  }
}
