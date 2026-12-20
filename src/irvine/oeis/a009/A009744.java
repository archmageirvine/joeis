package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009744 Expansion of e.g.f. tan(x)*sin(x) (even powers only).
 * @author Sean A. Irvine
 */
public class A009744 extends EgfSequence {

  /** Construct the sequence. */
  public A009744() {
    super(0, 2, "tan(x)*sin(x)");
  }
}
