package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009102 Expansion of e.g.f. cos(x)/(1+x).
 * @author Sean A. Irvine
 */
public class A009102 extends EgfSequence {

  /** Construct the sequence. */
  public A009102() {
    super(0, "cos(x)/(1+x)");
  }
}
