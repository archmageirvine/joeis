package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009076 Expansion of e.g.f. cos(tan(x)*exp(x)).
 * @author Sean A. Irvine
 */
public class A009076 extends EgfSequence {

  /** Construct the sequence. */
  public A009076() {
    super(0, "cos(tan(x)*exp(x))");
  }
}
