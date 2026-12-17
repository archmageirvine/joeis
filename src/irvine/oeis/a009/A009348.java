package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009348 Expansion of e.g.f.: log(1+sinh(tan(x))).
 * @author Sean A. Irvine
 */
public class A009348 extends EgfSequence {

  /** Construct the sequence. */
  public A009348() {
    super(0, "log(1+sinh(tan(x)))");
  }
}
