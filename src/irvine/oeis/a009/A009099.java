package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009099 Expansion of e.g.f. cos(x)*cos(tan(x)), even powers only.
 * @author Sean A. Irvine
 */
public class A009099 extends EgfSequence {

  /** Construct the sequence. */
  public A009099() {
    super(0, 2, "cos(x)*cos(tan(x))");
  }
}
