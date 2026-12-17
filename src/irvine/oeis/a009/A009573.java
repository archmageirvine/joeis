package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009573 Expansion of e.g.f. sinh(log(1+x))*cosh(x).
 * @author Sean A. Irvine
 */
public class A009573 extends EgfSequence {

  /** Construct the sequence. */
  public A009573() {
    super(0, "sinh(log(1+x))*cosh(x)");
  }
}
