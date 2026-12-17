package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009163 Expansion of e.g.f.: cosh(tan(x)*log(1+x)).
 * @author Sean A. Irvine
 */
public class A009163 extends EgfSequence {

  /** Construct the sequence. */
  public A009163() {
    super(0, "cosh((tan(x)*log(1+x)))");
  }
}
