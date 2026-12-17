package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009150 Expansion of e.g.f. cosh(sin(x)^2) (even coefficients).
 * @author Sean A. Irvine
 */
public class A009150 extends EgfSequence {

  /** Construct the sequence. */
  public A009150() {
    super(0, 2, "cosh((sin(x)^2))");
  }
}
