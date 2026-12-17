package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009183 Expansion of e.g.f.: cosh(x)/cosh(log(1+x)).
 * @author Sean A. Irvine
 */
public class A009183 extends EgfSequence {

  /** Construct the sequence. */
  public A009183() {
    super(0, "cosh(x)/cosh(log(1+x))");
  }
}
