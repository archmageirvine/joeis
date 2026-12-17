package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009601 Expansion of e.g.f.: sinh(tan(log(1+x))).
 * @author Sean A. Irvine
 */
public class A009601 extends EgfSequence {

  /** Construct the sequence. */
  public A009601() {
    super(0, "sinh(tan(log(1+x)))");
  }
}
