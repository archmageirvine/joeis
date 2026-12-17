package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009433 Expansion of e.g.f. log(1+x)/cosh(tan(x)).
 * @author Sean A. Irvine
 */
public class A009433 extends EgfSequence {

  /** Construct the sequence. */
  public A009433() {
    super(0, "log(1+x)/cosh(tan(x))");
  }
}
