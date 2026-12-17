package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009580 Expansion of e.g.f. sinh(log(1+x)*cosh(x)).
 * @author Sean A. Irvine
 */
public class A009580 extends EgfSequence {

  /** Construct the sequence. */
  public A009580() {
    super(0, "sinh((log(1+x)*cosh(x)))");
  }
}
