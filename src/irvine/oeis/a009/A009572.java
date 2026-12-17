package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009572 Expansion of e.g.f. sinh(log(1+x))*cos(x).
 * @author Sean A. Irvine
 */
public class A009572 extends EgfSequence {

  /** Construct the sequence. */
  public A009572() {
    super(0, "sinh(log(1+x))*cos(x)");
  }
}
