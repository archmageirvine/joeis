package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009608 Expansion of e.g.f. sinh(tan(x)*exp(x)).
 * @author Sean A. Irvine
 */
public class A009608 extends EgfSequence {

  /** Construct the sequence. */
  public A009608() {
    super(0, "sinh(tan(x)*exp(x))");
  }
}
