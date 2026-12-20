package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009547 Expansion of e.g.f. sin(x)*sin(sinh(x)) (even powers only).
 * @author Sean A. Irvine
 */
public class A009547 extends EgfSequence {

  /** Construct the sequence. */
  public A009547() {
    super(0, 2, "sin(x)*sin(sinh(x))");
  }
}
