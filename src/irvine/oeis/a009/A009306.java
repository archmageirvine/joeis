package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009306 Expansion of e.g.f.: log(1 + exp(x)*x).
 * @author Sean A. Irvine
 */
public class A009306 extends EgfSequence {

  /** Construct the sequence. */
  public A009306() {
    super(0, "log(1+(x*exp(x)))");
  }
}
