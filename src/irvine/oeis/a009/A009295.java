package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009295 Expansion of e.g.f.: exp(x)/cosh(sin(x)).
 * @author Sean A. Irvine
 */
public class A009295 extends EgfSequence {

  /** Construct the sequence. */
  public A009295() {
    super(0, "exp(x)/cosh(sin(x))");
  }
}
