package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009574 Expansion of e.g.f. sinh(log(1+x))*exp(x).
 * @author Sean A. Irvine
 */
public class A009574 extends EgfSequence {

  /** Construct the sequence. */
  public A009574() {
    super(0, "sinh(log(1+x))*exp(x)");
  }
}
