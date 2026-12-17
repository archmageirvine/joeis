package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009184 Expansion of e.g.f.: cosh(x)/exp(sin(x)).
 * @author Sean A. Irvine
 */
public class A009184 extends EgfSequence {

  /** Construct the sequence. */
  public A009184() {
    super(0, "cosh(x)/exp(sin(x))");
  }
}
