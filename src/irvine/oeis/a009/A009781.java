package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009781 Expansion of e.g.f.: tanh(log(1+x))/cosh(x).
 * @author Sean A. Irvine
 */
public class A009781 extends EgfSequence {

  /** Construct the sequence. */
  public A009781() {
    super(0, "tanh(log(1+x))/cosh(x)");
  }
}
