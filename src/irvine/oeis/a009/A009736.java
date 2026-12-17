package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009736 Expansion of e.g.f.: tan(x)*exp(sinh(x)).
 * @author Sean A. Irvine
 */
public class A009736 extends EgfSequence {

  /** Construct the sequence. */
  public A009736() {
    super(0, "exp(sinh(x))*tan(x)");
  }
}
