package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009105 Expansion of e.g.f. cos(x)/cos(sinh(x)), even powers only.
 * @author Sean A. Irvine
 */
public class A009105 extends EgfSequence {

  /** Construct the sequence. */
  public A009105() {
    super(0, 2, "cos(x)/cos(sinh(x))");
  }
}
