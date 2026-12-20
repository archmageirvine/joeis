package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009789 Expansion of e.g.f.: tanh(log(1+x)^2).
 * @author Sean A. Irvine
 */
public class A009789 extends EgfSequence {

  /** Construct the sequence. */
  public A009789() {
    super(0, "tanh(log(1+x)^2)");
  }
}
