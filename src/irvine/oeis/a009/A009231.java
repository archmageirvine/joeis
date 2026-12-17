package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009231 Expansion of e.g.f. exp(sinh(x)*log(1+x)).
 * @author Sean A. Irvine
 */
public class A009231 extends EgfSequence {

  /** Construct the sequence. */
  public A009231() {
    super(0, "exp((sinh(x)*log(1+x)))");
  }
}
