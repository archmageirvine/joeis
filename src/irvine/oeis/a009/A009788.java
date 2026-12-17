package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009788 Expansion of e.g.f.: tanh(log(1+x)/exp(x)).
 * @author Sean A. Irvine
 */
public class A009788 extends EgfSequence {

  /** Construct the sequence. */
  public A009788() {
    super(0, "tanh((log(1+x)/exp(x)))");
  }
}
