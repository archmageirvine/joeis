package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009337 Expansion of e.g.f.: log(1+sin(x))/exp(x).
 * @author Sean A. Irvine
 */
public class A009337 extends EgfSequence {

  /** Construct the sequence. */
  public A009337() {
    super(0, "log(1+sin(x))/exp(x)");
  }
}
