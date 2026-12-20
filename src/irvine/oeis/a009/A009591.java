package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009591 Expansion of e.g.f. sinh(sin(x)) * sin(x) (even powers only).
 * @author Sean A. Irvine
 */
public class A009591 extends EgfSequence {

  /** Construct the sequence. */
  public A009591() {
    super(0, 2, "sinh(sin(x)) * sin(x)");
  }
}
