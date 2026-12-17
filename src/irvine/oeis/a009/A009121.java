package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009121 Expansion of e.g.f. cosh(exp(x)*x).
 * @author Sean A. Irvine
 */
public class A009121 extends EgfSequence {

  /** Construct the sequence. */
  public A009121() {
    super(0, "cosh(x*exp(x))");
  }
}
