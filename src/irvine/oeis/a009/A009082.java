package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009082 Expansion of e.g.f. cos(tan(x)/cosh(x)), even terms only.
 * @author Sean A. Irvine
 */
public class A009082 extends EgfSequence {

  /** Construct the sequence. */
  public A009082() {
    super(0, 2, "cos((tan(x)/cosh(x)))");
  }
}
