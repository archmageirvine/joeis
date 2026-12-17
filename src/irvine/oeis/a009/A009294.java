package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009294 Expansion of e.g.f.: exp(x)/cosh(log(1+x)).
 * @author Sean A. Irvine
 */
public class A009294 extends EgfSequence {

  /** Construct the sequence. */
  public A009294() {
    super(0, "exp(x)/cosh(log(1+x))");
  }
}
