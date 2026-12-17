package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009725 Expansion of e.g.f.: tan(x)*(1+x).
 * @author Sean A. Irvine
 */
public class A009725 extends EgfSequence {

  /** Construct the sequence. */
  public A009725() {
    super(0, "tan(x)*(1+x)");
  }
}
