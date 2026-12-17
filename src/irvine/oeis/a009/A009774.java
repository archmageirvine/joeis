package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009774 Expansion of e.g.f.: tanh(log(1+tanh(x))).
 * @author Sean A. Irvine
 */
public class A009774 extends EgfSequence {

  /** Construct the sequence. */
  public A009774() {
    super(0, "tanh(log(1+tanh(x)))");
  }
}
