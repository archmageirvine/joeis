package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009108 Expansion of e.g.f. cos(x)/cosh(log(1+x)).
 * @author Sean A. Irvine
 */
public class A009108 extends EgfSequence {

  /** Construct the sequence. */
  public A009108() {
    super(0, "cos(x)/cosh(log(1+x))");
  }
}
