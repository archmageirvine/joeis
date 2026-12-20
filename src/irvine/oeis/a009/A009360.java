package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009360 Expansion of e.g.f. log(1+sinh(x)*x) (even powers only).
 * @author Sean A. Irvine
 */
public class A009360 extends EgfSequence {

  /** Construct the sequence. */
  public A009360() {
    super(0, 2, "log(1+sinh(x)*x)");
  }
}
