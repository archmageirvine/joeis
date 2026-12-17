package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009461 Expansion of e.g.f.: sin(log(1+x))/exp(x).
 * @author Sean A. Irvine
 */
public class A009461 extends EgfSequence {

  /** Construct the sequence. */
  public A009461() {
    super(0, "sin(log(1+x))/exp(x)");
  }
}
