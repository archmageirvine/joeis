package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009596 Expansion of e.g.f. sinh(sin(x)^2) (even powers only).
 * @author Sean A. Irvine
 */
public class A009596 extends EgfSequence {

  /** Construct the sequence. */
  public A009596() {
    super(0, 2, "sinh(sin(x)^2)");
  }
}
