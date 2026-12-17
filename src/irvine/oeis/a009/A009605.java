package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009605 Expansion of e.g.f. sinh(tan(x))*exp(x).
 * @author Sean A. Irvine
 */
public class A009605 extends EgfSequence {

  /** Construct the sequence. */
  public A009605() {
    super(0, "sinh(tan(x))*exp(x)");
  }
}
