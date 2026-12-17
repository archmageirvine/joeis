package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009248 Expansion of e.g.f.: exp(tan(x).exp(x)).
 * @author Sean A. Irvine
 */
public class A009248 extends EgfSequence {

  /** Construct the sequence. */
  public A009248() {
    super(0, "exp(tan(x)*exp(x))");
  }
}
