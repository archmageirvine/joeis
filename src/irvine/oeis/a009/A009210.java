package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009210 Expansion of e.g.f.: exp(sin(x)*cos(x)).
 * @author Sean A. Irvine
 */
public class A009210 extends EgfSequence {

  /** Construct the sequence. */
  public A009210() {
    super(0, "exp((sin(x)*cos(x)))");
  }
}
