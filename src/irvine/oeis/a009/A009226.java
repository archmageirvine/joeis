package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009226 Expansion of e.g.f.: exp(sinh(x))/cosh(x).
 * @author Sean A. Irvine
 */
public class A009226 extends EgfSequence {

  /** Construct the sequence. */
  public A009226() {
    super(0, "exp(sinh(x))/cosh(x)");
  }
}
