package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009487 Expansion of e.g.f.: sin(sinh(log(1+x))).
 * @author Sean A. Irvine
 */
public class A009487 extends EgfSequence {

  /** Construct the sequence. */
  public A009487() {
    super(0, "sin(sinh(log(1+x)))");
  }
}
