package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009229 Expansion of e.g.f. exp(sinh(x)*cosh(x)).
 * @author Sean A. Irvine
 */
public class A009229 extends EgfSequence {

  /** Construct the sequence. */
  public A009229() {
    super(0, "exp((sinh(x)*cosh(x)))");
  }
}
