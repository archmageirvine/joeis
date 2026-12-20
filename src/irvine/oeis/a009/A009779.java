package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009779 Expansion of e.g.f.: tanh(log(1+x))*log(1+x).
 * @author Sean A. Irvine
 */
public class A009779 extends EgfSequence {

  /** Construct the sequence. */
  public A009779() {
    super(0, "tanh(log(1+x))*log(1+x)");
  }
}
