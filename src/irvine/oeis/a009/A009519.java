package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009519 Expansion of e.g.f.: sin(tanh(log(1+x))).
 * @author Sean A. Irvine
 */
public class A009519 extends EgfSequence {

  /** Construct the sequence. */
  public A009519() {
    super(0, "sin(tanh(log(1+x)))");
  }
}
