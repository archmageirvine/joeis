package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009139 Expansion of e.g.f. cosh(log(1+x)/exp(x)).
 * @author Sean A. Irvine
 */
public class A009139 extends EgfSequence {

  /** Construct the sequence. */
  public A009139() {
    super(0, "cosh(log(1+x)/exp(x))");
  }
}
