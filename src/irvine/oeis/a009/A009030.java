package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009030 Expansion of e.g.f. cos(log(1+x)*exp(x)).
 * @author Sean A. Irvine
 */
public class A009030 extends EgfSequence {

  /** Construct the sequence. */
  public A009030() {
    super(0, "cos(log(1+x)*exp(x))");
  }
}
