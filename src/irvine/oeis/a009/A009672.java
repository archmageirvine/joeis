package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009672 Expansion of e.g.f. tan(sin(x)*exp(x)).
 * @author Sean A. Irvine
 */
public class A009672 extends EgfSequence {

  /** Construct the sequence. */
  public A009672() {
    super(0, "tan(sin(x)*exp(x))");
  }
}
