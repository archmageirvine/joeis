package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009106 Expansion of e.g.f. cos(x)/cos(tan(x)), even powers only.
 * @author Sean A. Irvine
 */
public class A009106 extends EgfSequence {

  /** Construct the sequence. */
  public A009106() {
    super(0, 2, "cos(x)/cos(tan(x))");
  }
}
