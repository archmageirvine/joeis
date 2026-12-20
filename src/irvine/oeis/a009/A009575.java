package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009575 E.g.f. sinh(log(1+x))*log(1+x).
 * @author Sean A. Irvine
 */
public class A009575 extends EgfSequence {

  /** Construct the sequence. */
  public A009575() {
    super(0, "sinh(log(1+x))*log(1+x)");
  }
}
