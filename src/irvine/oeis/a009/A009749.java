package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009749 Expansion of e.g.f. tan(x)*tan(sinh(x)), even powers only.
 * @author Sean A. Irvine
 */
public class A009749 extends EgfSequence {

  /** Construct the sequence. */
  public A009749() {
    super(0, 2, "tan(x)*tan(sinh(x))");
  }
}
