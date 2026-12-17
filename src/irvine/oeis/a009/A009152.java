package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009152 Expansion of e.g.f. cosh(sinh(x))/exp(x).
 * @author Sean A. Irvine
 */
public class A009152 extends EgfSequence {

  /** Construct the sequence. */
  public A009152() {
    super(0, "cosh(sinh(x))/exp(x)");
  }
}
