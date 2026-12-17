package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009432 Expansion of e.g.f. log(1+x)/cosh(sinh(x)).
 * @author Sean A. Irvine
 */
public class A009432 extends EgfSequence {

  /** Construct the sequence. */
  public A009432() {
    super(0, "log(1+x)/cosh(sinh(x))");
  }
}
