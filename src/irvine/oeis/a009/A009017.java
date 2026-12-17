package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009017 Expansion of e.g.f. cos(x*exp(x)).
 * @author Sean A. Irvine
 */
public class A009017 extends EgfSequence {

  /** Construct the sequence. */
  public A009017() {
    super(0, "cos(x*exp(x))");
  }
}
