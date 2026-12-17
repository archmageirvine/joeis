package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009110 Expansion of e.g.f. cos(x)/cosh(tan(x)), even powers only.
 * @author Sean A. Irvine
 */
public class A009110 extends EgfSequence {

  /** Construct the sequence. */
  public A009110() {
    super(0, 2, "cos(x)/cosh(tan(x))");
  }
}
