package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009437 Expansion of e.g.f. log(1+x)/exp(sinh(x)).
 * @author Sean A. Irvine
 */
public class A009437 extends EgfSequence {

  /** Construct the sequence. */
  public A009437() {
    super(0, "log(1+x)/exp(sinh(x))");
  }
}
