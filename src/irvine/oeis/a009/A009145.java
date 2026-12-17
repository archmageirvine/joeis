package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009145 Expansion of e.g.f.: cosh(sin(x))/exp(x).
 * @author Sean A. Irvine
 */
public class A009145 extends EgfSequence {

  /** Construct the sequence. */
  public A009145() {
    super(0, "cosh(sin(x))/exp(x)");
  }
}
