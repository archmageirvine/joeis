package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009215 Expansion of e.g.f.: exp(sin(x)/cosh(x)).
 * @author Sean A. Irvine
 */
public class A009215 extends EgfSequence {

  /** Construct the sequence. */
  public A009215() {
    super(0, "exp((sin(x)/cosh(x)))");
  }
}
