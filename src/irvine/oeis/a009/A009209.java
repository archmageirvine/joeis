package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009209 Expansion of e.g.f.: exp(sin(x))/exp(x).
 * @author Sean A. Irvine
 */
public class A009209 extends EgfSequence {

  /** Construct the sequence. */
  public A009209() {
    super(0, "exp(sin(x))/exp(x)");
  }
}
