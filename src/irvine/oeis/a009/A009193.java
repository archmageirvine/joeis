package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009193 Expansion of e.g.f.: exp(log(1+x)*cosh(x)).
 * @author Sean A. Irvine
 */
public class A009193 extends EgfSequence {

  /** Construct the sequence. */
  public A009193() {
    super(0, "exp((log(1+x)*cosh(x)))");
  }
}
