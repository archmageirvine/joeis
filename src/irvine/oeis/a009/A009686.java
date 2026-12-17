package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009686 Expansion of tan(sinh(x).exp(x)).
 * @author Sean A. Irvine
 */
public class A009686 extends EgfSequence {

  /** Construct the sequence. */
  public A009686() {
    super(0, "tan(sinh(x)*exp(x))");
  }
}
