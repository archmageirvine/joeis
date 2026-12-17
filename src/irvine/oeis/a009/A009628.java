package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009628 Expansion of e.g.f.: sinh(x)/(1+x).
 * @author Sean A. Irvine
 */
public class A009628 extends EgfSequence {

  /** Construct the sequence. */
  public A009628() {
    super(0, "sinh(x)/(1+x)");
  }
}
