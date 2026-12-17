package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009676 Expansion of e.g.f.: tan(sinh(log(1+x))).
 * @author Sean A. Irvine
 */
public class A009676 extends EgfSequence {

  /** Construct the sequence. */
  public A009676() {
    super(0, "tan(sinh(log(1+x)))");
  }
}
