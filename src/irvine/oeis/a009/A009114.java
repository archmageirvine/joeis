package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009114 Expansion of e.g.f. cos(x)/exp(tan(x)).
 * @author Sean A. Irvine
 */
public class A009114 extends EgfSequence {

  /** Construct the sequence. */
  public A009114() {
    super(0, "cos(x)/exp(tan(x))");
  }
}
