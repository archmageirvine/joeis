package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009606 Expansion of e.g.f. sinh(tan(x))*sin(x) (even powers only).
 * @author Sean A. Irvine
 */
public class A009606 extends EgfSequence {

  /** Construct the sequence. */
  public A009606() {
    super(0, 2, "sinh(tan(x))*sin(x)");
  }
}
