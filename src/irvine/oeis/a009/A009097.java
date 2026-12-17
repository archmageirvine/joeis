package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009097 Expansion of e.g.f. cos(x)*cos(log(1+x)).
 * @author Sean A. Irvine
 */
public class A009097 extends EgfSequence {

  /** Construct the sequence. */
  public A009097() {
    super(0, "cos(x)*cos(log(1+x))");
  }
}
