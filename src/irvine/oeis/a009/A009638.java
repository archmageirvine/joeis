package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009638 Expansion of e.g.f.: tan(log(1+sinh(x))).
 * @author Sean A. Irvine
 */
public class A009638 extends EgfSequence {

  /** Construct the sequence. */
  public A009638() {
    super(0, "tan(log(1+sinh(x)))");
  }
}
