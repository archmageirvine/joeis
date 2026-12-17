package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009154 E.g.f.: Expansion of cosh(sinh(x)*log(1+x)).
 * @author Sean A. Irvine
 */
public class A009154 extends EgfSequence {

  /** Construct the sequence. */
  public A009154() {
    super(0, "cosh((sinh(x)*log(1+x)))");
  }
}
