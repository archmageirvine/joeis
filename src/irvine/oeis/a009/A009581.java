package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009581 Expansion of e.g.f. sinh(log(1+x)*exp(x)).
 * @author Sean A. Irvine
 */
public class A009581 extends EgfSequence {

  /** Construct the sequence. */
  public A009581() {
    super(0, "sinh(log(1+x)*exp(x))");
  }
}
