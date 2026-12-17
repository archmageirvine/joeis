package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009477 Expansion of e.g.f.: sin(sin(x))*exp(x).
 * @author Sean A. Irvine
 */
public class A009477 extends EgfSequence {

  /** Construct the sequence. */
  public A009477() {
    super(0, "sin(sin(x))*exp(x)");
  }
}
