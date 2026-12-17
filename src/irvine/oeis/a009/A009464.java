package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009464 Expansion of e.g.f.: sin(log(1+x)*exp(x)).
 * @author Sean A. Irvine
 */
public class A009464 extends EgfSequence {

  /** Construct the sequence. */
  public A009464() {
    super(0, "sin(log(1+x)*exp(x))");
  }
}
