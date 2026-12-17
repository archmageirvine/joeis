package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009532 Expansion of e.g.f.: sin(x)*cos(log(1+x)).
 * @author Sean A. Irvine
 */
public class A009532 extends EgfSequence {

  /** Construct the sequence. */
  public A009532() {
    super(0, "cos(log(1+x))*sin(x)");
  }
}
