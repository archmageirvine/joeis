package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009546 Expansion of e.g.f. sin(x)*sin(sin(x)) (even powers only).
 * @author Sean A. Irvine
 */
public class A009546 extends EgfSequence {

  /** Construct the sequence. */
  public A009546() {
    super(0, 2, "sin(x)*sin(sin(x))");
  }
}
