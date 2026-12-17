package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009048 Expansion of e.g.f. cos(sin(x)*exp(x)).
 * @author Sean A. Irvine
 */
public class A009048 extends EgfSequence {

  /** Construct the sequence. */
  public A009048() {
    super(0, "cos(sin(x)*exp(x))");
  }
}
