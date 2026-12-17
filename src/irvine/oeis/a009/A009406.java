package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009406 Expansion of e.g.f.: log(1+x)*cos(sin(x)).
 * @author Sean A. Irvine
 */
public class A009406 extends EgfSequence {

  /** Construct the sequence. */
  public A009406() {
    super(0, "log(1+x)*cos(sin(x))");
  }
}
