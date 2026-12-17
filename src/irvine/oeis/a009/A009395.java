package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009395 Expansion of e.g.f.: log(1 + tanh(x)*exp(x)).
 * @author Sean A. Irvine
 */
public class A009395 extends EgfSequence {

  /** Construct the sequence. */
  public A009395() {
    super(0, "log(1+(tanh(x)*exp(x)))");
  }
}
