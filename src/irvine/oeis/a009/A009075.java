package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009075 Expansion of e.g.f. cos(tan(x)*cosh(x)), even terms only.
 * @author Sean A. Irvine
 */
public class A009075 extends EgfSequence {

  /** Construct the sequence. */
  public A009075() {
    super(0, 2, "cos((tan(x)*cosh(x)))");
  }
}
