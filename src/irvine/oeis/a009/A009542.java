package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009542 Expansion of e.g.f. sin(x)*exp(sinh(x)).
 * @author Sean A. Irvine
 */
public class A009542 extends EgfSequence {

  /** Construct the sequence. */
  public A009542() {
    super(0, "exp(sinh(x))*sin(x)");
  }
}
