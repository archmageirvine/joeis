package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009654 Expansion of e.g.f.: tan(log(1+x)/exp(x)).
 * @author Sean A. Irvine
 */
public class A009654 extends EgfSequence {

  /** Construct the sequence. */
  public A009654() {
    super(0, "tan(log(1+x)/exp(x))");
  }
}
