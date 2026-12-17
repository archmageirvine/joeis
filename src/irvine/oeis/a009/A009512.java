package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009512 E.g.f.: Expansion of sin(tan(x)*exp(x)).
 * @author Sean A. Irvine
 */
public class A009512 extends EgfSequence {

  /** Construct the sequence. */
  public A009512() {
    super(0, "sin(tan(x)*exp(x))");
  }
}
