package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009707 Expansion of e.g.f. tan(tan(x)*x) (even powers only).
 * @author Sean A. Irvine
 */
public class A009707 extends EgfSequence {

  /** Construct the sequence. */
  public A009707() {
    super(0, 2, "tan(tan(x)*x)");
  }
}
