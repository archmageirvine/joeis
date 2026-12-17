package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009681 Expansion of tan(sinh(x))*exp(x).
 * @author Sean A. Irvine
 */
public class A009681 extends EgfSequence {

  /** Construct the sequence. */
  public A009681() {
    super(0, "tan(sinh(x))*exp(x)");
  }
}
