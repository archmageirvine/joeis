package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009244 Expansion of e.g.f.: exp(tan(x))/cos(x).
 * @author Sean A. Irvine
 */
public class A009244 extends EgfSequence {

  /** Construct the sequence. */
  public A009244() {
    super(0, "exp(tan(x))/cos(x)");
  }
}
